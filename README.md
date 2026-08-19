# 🛒 AI Shopping Cart

> An intelligent shopping assistant that understands natural language and helps users discover products, manage their cart, and shop through conversation.

## ✨ Overview

**AI Shopping Cart** is a full-stack e-commerce application that combines a modern shopping interface with an AI-powered conversational experience.

Instead of manually searching through products, users can interact with the shopping assistant using natural language, making the shopping experience faster, simpler, and more intuitive.

### 💡 Example

**User:**  
"I need wireless headphones under ₹3000"

**AI:**  
"Here are some wireless headphones under ₹3000. Would you prefer better battery life or noise cancellation?"

**User:**  
"Better battery life"

**AI:**  
"Here are the best matches for you."

---

## 🚀 Features

- 🤖 AI-powered shopping assistant
- 💬 Natural language interaction
- 🔎 Intelligent product search
- 🛍️ Shopping cart management
- ⚡ Real-time frontend and backend communication
- 🌐 RESTful APIs
- 📦 Product-based recommendations
- 🧩 Modular backend architecture
- 🐳 Docker support
- 💻 Modern web interface

---

## 🏗️ Architecture

```text
                 👤 User
                    │
                    ▼
        ┌────────────────────────┐
        │      React Frontend    │
        │                        │
        │  Shopping Interface    │
        │  AI Chat Interface     │
        │  Cart Management       │
        └────────────┬───────────┘
                     │
                  REST API
                     │
                     ▼
        ┌────────────────────────┐
        │    Spring Boot API     │
        │                        │
        │     Controllers        │
        │        ↓               │
        │      Services          │
        │        ↓               │
        │    Business Logic      │
        └────────────┬───────────┘
                     │
                     ▼
        ┌────────────────────────┐
        │     AI / Shopping      │
        │       Services         │
        └────────────────────────┘
