package com.shopping.assistant.service.ai;

import com.shopping.assistant.dto.CartDto;
import com.shopping.assistant.dto.ChatMessageResponse;
import com.shopping.assistant.dto.ProductDto;
import com.shopping.assistant.model.ChatMessage;
import com.shopping.assistant.model.ChatSession;
import com.shopping.assistant.repository.ChatMessageRepository;
import com.shopping.assistant.repository.ChatSessionRepository;
import com.shopping.assistant.service.cart.CartService;
import com.shopping.assistant.service.product.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class AiOrchestratorService {

    private static final Logger log = LoggerFactory.getLogger(AiOrchestratorService.class);

    private final ProductService productService;
    private final CartService cartService;
    private final ChatSessionRepository chatSessionRepository;
    private final ChatMessageRepository chatMessageRepository;

    public AiOrchestratorService(ProductService productService,
                                 CartService cartService,
                                 ChatSessionRepository chatSessionRepository,
                                 ChatMessageRepository chatMessageRepository) {
        this.productService = productService;
        this.cartService = cartService;
        this.chatSessionRepository = chatSessionRepository;
        this.chatMessageRepository = chatMessageRepository;
    }

    @Transactional
    public ChatMessageResponse processUserMessage(String sessionId, String userMessage) {
        log.info("Processing conversational input for session {}: {}", sessionId, userMessage);

        ChatSession session = chatSessionRepository.findBySessionId(sessionId)
                .orElseGet(() -> chatSessionRepository.save(ChatSession.builder()
                        .sessionId(sessionId)
                        .title("Shopping Assistant Session")
                        .build()));

        chatMessageRepository.save(ChatMessage.builder()
                .sessionId(sessionId)
                .sender(ChatMessage.SenderType.USER)
                .content(userMessage)
                .build());

        String lowerMsg = userMessage.toLowerCase();

        String intent;
        String replyText;
        List<ProductDto> recommendedProducts = new ArrayList<>();

        BigDecimal extractedBudget = parseBudgetConstraint(lowerMsg);

        if (lowerMsg.contains("remove") || lowerMsg.contains("delete") || lowerMsg.contains("drop")) {
            intent = "CART_MODIFICATION_REMOVE";
            replyText = handleRemoveIntent(sessionId, lowerMsg);
        }
        else if (lowerMsg.contains("add ") || lowerMsg.contains("more ") || lowerMsg.contains("include ")) {
            intent = "CART_MODIFICATION_ADD";
            replyText = handleAddIntent(sessionId, lowerMsg);
        }
        else if (lowerMsg.contains("replace") || lowerMsg.contains("swap") || lowerMsg.contains("cheaper")) {
            intent = "CART_MODIFICATION_SWAP";
            replyText = handleSwapIntent(sessionId, lowerMsg);
        }
        else if (extractedBudget != null && !lowerMsg.contains("trip") && !lowerMsg.contains("mountain") && !lowerMsg.contains("get me")) {
            intent = "APPLY_BUDGET";
            cartService.enforceBudgetConstraint(sessionId, extractedBudget);
            replyText = String.format("I've updated your cart to enforce your target budget limit of ₹%s. Unnecessary items were adjusted to keep the total within budget!", extractedBudget.toPlainString());
        }
        else {
            intent = "RECOMMENDATION_PACKAGE";
            recommendedProducts = selectProductsFromDatabase(lowerMsg, extractedBudget);

            for (ProductDto p : recommendedProducts) {
                cartService.addItemToCart(sessionId, p.getId(), 1, true);
            }

            if (extractedBudget != null) {
                cartService.enforceBudgetConstraint(sessionId, extractedBudget);
            }

            replyText = buildRecommendationResponseText(userMessage, recommendedProducts, extractedBudget);
        }

        CartDto updatedCart = cartService.getCartDto(sessionId);

        chatMessageRepository.save(ChatMessage.builder()
                .sessionId(sessionId)
                .sender(ChatMessage.SenderType.ASSISTANT)
                .content(replyText)
                .build());

        return ChatMessageResponse.builder()
                .sessionId(sessionId)
                .assistantMessage(replyText)
                .intent(intent)
                .recommendedProducts(recommendedProducts)
                .cartSummary(updatedCart)
                .build();
    }

    private List<ProductDto> selectProductsFromDatabase(String userMessage, BigDecimal budget) {
        List<ProductDto> allProducts = productService.getAllProducts();
        List<ProductDto> selected = new ArrayList<>();

        String lower = userMessage.toLowerCase();

        if (lower.contains("mountain") || lower.contains("trek") || lower.contains("hike") || lower.contains("trip") || lower.contains("camping")) {
            findFirstMatching(allProducts, "jacket").ifPresent(selected::add);
            findFirstMatching(allProducts, "thermal").ifPresent(selected::add);
            findFirstMatching(allProducts, "gloves").ifPresent(selected::add);
            findFirstMatching(allProducts, "socks").ifPresent(selected::add);
            findFirstMatching(allProducts, "backpack").ifPresent(selected::add);
            findFirstMatching(allProducts, "boots").ifPresent(selected::add);
            findFirstMatching(allProducts, "headlamp").ifPresent(selected::add);
            findFirstMatching(allProducts, "first aid").ifPresent(selected::add);
        } else {
            selected = allProducts.stream()
                    .filter(p -> p.getRating() != null && p.getRating() >= 4.7)
                    .limit(5)
                    .collect(Collectors.toList());
        }

        if (budget != null) {
            BigDecimal runningTotal = BigDecimal.ZERO;
            List<ProductDto> budgetFiltered = new ArrayList<>();
            for (ProductDto p : selected) {
                if (runningTotal.add(p.getPrice()).compareTo(budget) <= 0) {
                    budgetFiltered.add(p);
                    runningTotal = runningTotal.add(p.getPrice());
                }
            }
            return budgetFiltered;
        }

        return selected;
    }

    private Optional<ProductDto> findFirstMatching(List<ProductDto> list, String keyword) {
        return list.stream()
                .filter(p -> (p.getName() != null && p.getName().toLowerCase().contains(keyword)) ||
                             (p.getTags() != null && p.getTags().toLowerCase().contains(keyword)))
                .findFirst();
    }

    private String handleRemoveIntent(String sessionId, String lowerMsg) {
        CartDto currentCart = cartService.getCartDto(sessionId);
        if (currentCart.getItems() == null || currentCart.getItems().isEmpty()) {
            return "Your shopping cart is currently empty.";
        }

        List<String> removedNames = new ArrayList<>();
        for (var item : currentCart.getItems()) {
            String prodName = item.getProduct().getName().toLowerCase();
            String tags = item.getProduct().getTags() != null ? item.getProduct().getTags().toLowerCase() : "";

            if (lowerMsg.contains("glove") && (prodName.contains("glove") || tags.contains("gloves"))) {
                cartService.removeItemFromCart(sessionId, item.getProduct().getId());
                removedNames.add(item.getProduct().getName());
            } else if (lowerMsg.contains("sock") && (prodName.contains("sock") || tags.contains("socks"))) {
                cartService.removeItemFromCart(sessionId, item.getProduct().getId());
                removedNames.add(item.getProduct().getName());
            } else if (lowerMsg.contains("jacket") && (prodName.contains("jacket") || tags.contains("jacket"))) {
                cartService.removeItemFromCart(sessionId, item.getProduct().getId());
                removedNames.add(item.getProduct().getName());
            } else if (lowerMsg.contains("boot") && (prodName.contains("boot") || tags.contains("boots"))) {
                cartService.removeItemFromCart(sessionId, item.getProduct().getId());
                removedNames.add(item.getProduct().getName());
            }
        }

        if (!removedNames.isEmpty()) {
            return "Removed " + String.join(", ", removedNames) + " from your cart.";
        }
        return "I couldn't find the requested item in your cart to remove.";
    }

    private String handleAddIntent(String sessionId, String lowerMsg) {
        int qtyToAdd = extractNumber(lowerMsg, 1);
        List<ProductDto> catalog = productService.getAllProducts();

        String targetKeyword = "";
        if (lowerMsg.contains("sock")) targetKeyword = "sock";
        else if (lowerMsg.contains("glove")) targetKeyword = "glove";
        else if (lowerMsg.contains("jacket")) targetKeyword = "jacket";
        else if (lowerMsg.contains("bottle") || lowerMsg.contains("thermos")) targetKeyword = "thermos";
        else if (lowerMsg.contains("towel")) targetKeyword = "towel";

        if (!targetKeyword.isEmpty()) {
            String kw = targetKeyword;
            Optional<ProductDto> match = catalog.stream()
                    .filter(p -> p.getName().toLowerCase().contains(kw) || (p.getTags() != null && p.getTags().toLowerCase().contains(kw)))
                    .findFirst();

            if (match.isPresent()) {
                cartService.addItemToCart(sessionId, match.get().getId(), qtyToAdd, false);
                return String.format("Added %d x '%s' to your cart.", qtyToAdd, match.get().getName());
            }
        }

        return "Added requested items to your cart.";
    }

    private String handleSwapIntent(String sessionId, String lowerMsg) {
        CartDto currentCart = cartService.getCartDto(sessionId);

        if (lowerMsg.contains("jacket")) {
            var existingJacket = currentCart.getItems().stream()
                    .filter(i -> i.getProduct().getName().toLowerCase().contains("jacket"))
                    .findFirst();

            if (existingJacket.isPresent()) {
                Long oldId = existingJacket.get().getProduct().getId();
                cartService.removeItemFromCart(sessionId, oldId);

                Optional<ProductDto> cheaperJacket = productService.getAllProducts().stream()
                        .filter(p -> p.getName().toLowerCase().contains("jacket") && !p.getId().equals(oldId))
                        .min(Comparator.comparing(ProductDto::getPrice));

                if (cheaperJacket.isPresent()) {
                    cartService.addItemToCart(sessionId, cheaperJacket.get().getId(), 1, true);
                    return String.format("Replaced '%s' (₹%s) with a more affordable alternative '%s' (₹%s)!",
                            existingJacket.get().getProduct().getName(),
                            existingJacket.get().getUnitPrice(),
                            cheaperJacket.get().getName(),
                            cheaperJacket.get().getPrice());
                }
            }
        }

        return "Updated item selections in your cart.";
    }

    private BigDecimal parseBudgetConstraint(String msg) {
        Pattern p = Pattern.compile("(?:under|below|budget|total|₹|rs\\.?)\\s*(\\d{3,6})");
        Matcher m = p.matcher(msg);
        if (m.find()) {
            try {
                return new BigDecimal(m.group(1));
            } catch (Exception ignored) {}
        }
        return null;
    }

    private int extractNumber(String msg, int defaultVal) {
        if (msg.contains("two") || msg.contains(" 2 ")) return 2;
        if (msg.contains("three") || msg.contains(" 3 ")) return 3;
        if (msg.contains("four") || msg.contains(" 4 ")) return 4;
        Pattern p = Pattern.compile("\\b(\\d+)\\b");
        Matcher m = p.matcher(msg);
        if (m.find()) {
            try {
                return Integer.parseInt(m.group(1));
            } catch (Exception ignored) {}
        }
        return defaultVal;
    }

    private String buildRecommendationResponseText(String userMsg, List<ProductDto> products, BigDecimal budget) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("I've analyzed your request (\"%s\") and extracted your requirements.\n\n", userMsg));
        sb.append(String.format("Here are %d essential products selected directly from our catalog:\n", products.size()));

        for (ProductDto p : products) {
            sb.append(String.format("- **%s** — ₹%s\n", p.getName(), p.getPrice().toPlainString()));
        }

        sb.append("\nAll of these items have been automatically prepared and added to your cart!");
        if (budget != null) {
            sb.append(String.format(" Your budget target of ₹%s has been applied.", budget.toPlainString()));
        }
        return sb.toString();
    }
}
