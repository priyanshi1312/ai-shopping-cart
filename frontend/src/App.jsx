import React, { useState, useEffect, useRef } from 'react';
import ReactDOM from 'react-dom/client';
import { fetchCart, sendChatMessage } from './services/api.js';
import './index.css';
function App() {
  const [sessionId] = useState(() => {
    let saved = localStorage.getItem('shopping_session_id');
    if (!saved) {
      saved = 'sess-' + Math.random().toString(36).substring(2, 10);
      localStorage.setItem('shopping_session_id', saved);
    }
    return saved;
  });

  const [messages, setMessages] = useState([
    {
      id: 1,
      sender: 'ASSISTANT',
      content: 'Hello! I am your AI Shopping Assistant. Tell me what trip, occasion, or goal you have, and I will recommend real catalog essentials and build your cart automatically!',
      recommendedProducts: []
    }
  ]);

  const [inputMessage, setInputMessage] = useState('');
  const [loading, setLoading] = useState(false);
  const [cart, setCart] = useState({ items: [], totalPrice: 0, totalItems: 0, budgetTarget: null });
  const [showCheckout, setShowCheckout] = useState(false);
  const [orderComplete, setOrderComplete] = useState(null);

  const messagesEndRef = useRef(null);

  const scrollToBottom = () => {
    messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
  };

  useEffect(() => {
    scrollToBottom();
  }, [messages]);

  // Load initial cart
  useEffect(() => {
    fetchCart(sessionId).then(data => {
      if (data) setCart(data);
    });
  }, [sessionId]);

  const handleSendMessage = async (customText) => {
    const textToSend = customText || inputMessage;
    if (!textToSend.trim() || loading) return;

    const userMsgObj = {
      id: Date.now(),
      sender: 'USER',
      content: textToSend
    };

    setMessages(prev => [...prev, userMsgObj]);
    if (!customText) setInputMessage('');
    setLoading(true);

    try {
      const response = await sendChatMessage(sessionId, textToSend);

      const assistantMsgObj = {
        id: Date.now() + 1,
        sender: 'ASSISTANT',
        content: response.assistantMessage,
        recommendedProducts: response.recommendedProducts || []
      };

      setMessages(prev => [...prev, assistantMsgObj]);
      if (response.cartSummary) {
        setCart(response.cartSummary);
      }
    } catch (err) {
      setMessages(prev => [
        ...prev,
        {
          id: Date.now() + 1,
          sender: 'ASSISTANT',
          content: 'Sorry, I had trouble connecting to the catalog server. Please make sure the Spring Boot backend is running.'
        }
      ]);
    } finally {
      setLoading(false);
    }
  };

  const handleUpdateQty = async (productId, delta) => {
    const item = cart.items.find(i => i.product.id === productId);
    if (!item) return;

    const newQty = item.quantity + delta;
    const updated = await updateCartItem(sessionId, productId, newQty);
    if (updated) setCart(updated);
  };

  const handleRemoveItem = async (productId) => {
    const updated = await removeCartItem(sessionId, productId);
    if (updated) setCart(updated);
  };

  const handleCheckoutSubmit = async () => {
    try {
      const res = await processCheckout(sessionId, "123 Mountain View Ave, Shimla, India", "UPI / Card");
      setOrderComplete(res);
      setCart({ items: [], totalPrice: 0, totalItems: 0 });
    } catch (err) {
      alert("Checkout failed. Please try again.");
    }
  };

  const prompts = [
    "🏔️ 5-day mountain trip under ₹5000",
    "🧤 Remove the gloves",
    "🧦 Add two more pairs of socks",
    "🧥 Replace the jacket with something cheaper",
    "💰 Keep total under ₹4000"
  ];

  return (
    <div className="app-container">
      {/* Header Navbar */}
      <header className="navbar">
        <div className="brand">
          <div className="brand-icon">
            <i className="fa-solid fa-robot"></i>
          </div>
          <div>
            <div className="brand-title">Conversational AI Shopping Assistant</div>
            <div style={{ fontSize: '12px', color: '#94a3b8' }}>Powered by Spring AI & Ollama (Local LLM)</div>
          </div>
        </div>
        <div className="status-badge">
          <div className="pulse-dot"></div>
          <span>MySQL Catalog Active</span>
        </div>
      </header>

      {/* Dashboard Split View */}
      <div className="dashboard-grid">
        {/* Left Chat Window */}
        <div className="chat-panel">
          <div className="chat-header">
            <div className="chat-title">
              <i className="fa-solid fa-comments" style={{ color: '#6366f1' }}></i>
              AI Conversational Agent
            </div>
            <span style={{ fontSize: '12px', color: '#64748b' }}>Session: {sessionId}</span>
          </div>

          <div className="messages-feed">
            {messages.map((msg) => (
              <div key={msg.id} className={`message-row ${msg.sender.toLowerCase()}`}>
                <div className="bubble">
                  {msg.content}
                  {msg.recommendedProducts && msg.recommendedProducts.length > 0 && (
                    <div className="products-grid">
                      {msg.recommendedProducts.map(p => (
                        <div key={p.id} className="product-card">
                          <img src={p.imageUrl} alt={p.name} className="product-img" />
                          <div className="product-info">
                            <div className="product-title">{p.name}</div>
                            <div className="product-price">₹{p.price}</div>
                            <div className="product-tag">{p.categoryName || 'Essential'}</div>
                          </div>
                        </div>
                      ))}
                    </div>
                  )}
                </div>
              </div>
            ))}
            {loading && (
              <div className="message-row assistant">
                <div className="bubble" style={{ display: 'flex', alignItems: 'center', gap: '8px' }}>
                  <i className="fa-solid fa-spinner fa-spin" style={{ color: '#6366f1' }}></i>
                  AI is searching catalog and preparing items...
                </div>
              </div>
            )}
            <div ref={messagesEndRef} />
          </div>

          {/* Quick Prompt Chips */}
          <div className="prompt-chips">
            {prompts.map((p, idx) => (
              <button key={idx} className="chip-btn" onClick={() => handleSendMessage(p)}>
                {p}
              </button>
            ))}
          </div>

          {/* Input Bar */}
          <div className="chat-input-area">
            <input
              type="text"
              className="chat-input"
              placeholder="e.g. I have a 5-day trip to the mountains. Get me all essentials under ₹5000..."
              value={inputMessage}
              onChange={(e) => setInputMessage(e.target.value)}
              onKeyDown={(e) => e.key === 'Enter' && handleSendMessage()}
            />
            <button className="send-btn" onClick={() => handleSendMessage()}>
              <span>Send</span>
              <i className="fa-solid fa-paper-plane"></i>
            </button>
          </div>
        </div>

        {/* Right Cart Drawer & Budget Tracker */}
        <div className="cart-panel">
          <div className="cart-header">
            <div className="cart-title">
              <i className="fa-solid fa-basket-shopping" style={{ color: '#10b981' }}></i>
              Shopping Cart
            </div>
            <span className="cart-count-badge">{cart.totalItems || 0} Items</span>
          </div>

          {/* Budget Tracker */}
          <div className="budget-box">
            <div className="budget-header">
              <span>Target Budget: <strong>{cart.budgetTarget ? `₹${cart.budgetTarget}` : 'Not set'}</strong></span>
              <span className="budget-amount">Cart: ₹{cart.totalPrice || 0}</span>
            </div>
            <div className="budget-bar-track">
              <div
                className={`budget-bar-fill ${cart.budgetTarget && cart.totalPrice > cart.budgetTarget ? 'over-budget' : ''}`}
                style={{
                  width: cart.budgetTarget ? `${Math.min(100, (cart.totalPrice / cart.budgetTarget) * 100)}%` : '0%'
                }}
              />
            </div>
          </div>

          {/* Cart Items List */}
          <div className="cart-items-list">
            {cart.items && cart.items.length > 0 ? (
              cart.items.map((item) => (
                <div key={item.id} className="cart-item-card">
                  <img src={item.product.imageUrl} alt={item.product.name} className="cart-item-img" />
                  <div className="cart-item-details">
                    <div className="cart-item-name">{item.product.name}</div>
                    <div className="cart-item-price">₹{item.unitPrice} × {item.quantity} = ₹{item.itemTotal}</div>
                  </div>
                  <div className="cart-qty-controls">
                    <button className="qty-btn" onClick={() => handleUpdateQty(item.product.id, -1)}>-</button>
                    <span className="qty-val">{item.quantity}</span>
                    <button className="qty-btn" onClick={() => handleUpdateQty(item.product.id, 1)}>+</button>
                    <button className="delete-btn" onClick={() => handleRemoveItem(item.product.id)}>
                      <i className="fa-solid fa-trash-can"></i>
                    </button>
                  </div>
                </div>
              ))
            ) : (
              <div style={{ textAlign: 'center', color: '#64748b', marginTop: '40px' }}>
                <i className="fa-solid fa-cart-flatbed" style={{ fontSize: '40px', marginBottom: '12px' }}></i>
                <p>Your cart is empty.</p>
                <p style={{ fontSize: '12px' }}>Type a trip request in the chat to auto-fill!</p>
              </div>
            )}
          </div>

          {/* Cart Footer */}
          <div className="cart-footer">
            <div className="summary-row total">
              <span>Total Price</span>
              <span>₹{cart.totalPrice || 0}</span>
            </div>
            <button
              className="checkout-btn"
              disabled={!cart.items || cart.items.length === 0}
              onClick={() => setShowCheckout(true)}
              style={{ opacity: (!cart.items || cart.items.length === 0) ? 0.5 : 1 }}
            >
              <i className="fa-solid fa-credit-card" style={{ marginRight: '8px' }}></i>
              Proceed to Checkout
            </button>
          </div>
        </div>
      </div>

      {/* Checkout Modal */}
      {showCheckout && (
        <div className="modal-overlay">
          <div className="modal-content">
            <div className="modal-header">
              <div className="modal-title">Order Checkout</div>
              <button className="close-btn" onClick={() => setShowCheckout(false)}>&times;</button>
            </div>

            {!orderComplete ? (
              <>
                <div style={{ fontSize: '14px', color: '#94a3b8' }}>
                  Review your items and confirm order placement:
                </div>
                <div style={{ background: 'rgba(255,255,255,0.05)', padding: '12px', borderRadius: '8px' }}>
                  <div>Total Items: <strong>{cart.totalItems}</strong></div>
                  <div>Grand Total: <strong style={{ color: '#10b981' }}>₹{cart.totalPrice}</strong></div>
                </div>
                <button className="checkout-btn" onClick={handleCheckoutSubmit}>
                  Confirm & Pay ₹{cart.totalPrice}
                </button>
              </>
            ) : (
              <div style={{ textAlign: 'center', padding: '20px 0' }}>
                <i className="fa-solid fa-circle-check" style={{ fontSize: '48px', color: '#10b981', marginBottom: '16px' }}></i>
                <h3>Order Placed Successfully!</h3>
                <p style={{ color: '#94a3b8', fontSize: '14px', margin: '8px 0 16px 0' }}>
                  Order ID: #{orderComplete.orderId}
                </p>
                <button className="checkout-btn" onClick={() => { setShowCheckout(false); setOrderComplete(null); }}>
                  Close
                </button>
              </div>
            )}
          </div>
        </div>
      )}
    </div>
  );
}

ReactDOM.createRoot(document.getElementById('root')).render(<App />);
