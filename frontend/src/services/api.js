const BASE_URL = 'http://localhost:8080/api/v1';

export async function sendChatMessage(sessionId, message) {
  try {
    const response = await fetch(`${BASE_URL}/chat/message`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ sessionId, message })
    });
    return await response.json();
  } catch (err) {
    console.error("Failed to connect to backend:", err);
    throw err;
  }
}

export async function fetchCart(sessionId) {
  try {
    const response = await fetch(`${BASE_URL}/cart?sessionId=${sessionId}`);
    return await response.json();
  } catch (err) {
    console.error("Failed to fetch cart:", err);
    return null;
  }
}

export async function updateCartItem(sessionId, productId, quantity) {
  try {
    const response = await fetch(`${BASE_URL}/cart/items/${productId}?sessionId=${sessionId}&quantity=${quantity}`, {
      method: 'PUT'
    });
    return await response.json();
  } catch (err) {
    console.error("Failed to update cart item:", err);
  }
}

export async function removeCartItem(sessionId, productId) {
  try {
    const response = await fetch(`${BASE_URL}/cart/items/${productId}?sessionId=${sessionId}`, {
      method: 'DELETE'
    });
    return await response.json();
  } catch (err) {
    console.error("Failed to remove cart item:", err);
  }
}

export async function processCheckout(sessionId, shippingAddress, paymentMethod) {
  try {
    const response = await fetch(`${BASE_URL}/checkout`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ sessionId, shippingAddress, paymentMethod })
    });
    return await response.json();
  } catch (err) {
    console.error("Checkout failed:", err);
    throw err;
  }
}
