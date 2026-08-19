# 🛒 AI Shopping Cart

An AI-powered conversational shopping assistant that understands what a user needs in natural language, identifies the required products, and automatically builds a personalized shopping cart.

Instead of manually searching for every product, users can simply describe their requirement — for example:

> **"I want all the essentials for my first day of school."**

The application interprets the request, determines the relevant items, and prepares a complete shopping cart based on the user's intent.

---

## ✨ Key Features

### 💬 Conversational Shopping

Users can interact with the application using natural language instead of traditional product filters.

**Example:**

```text
User:
I want everything I need for my first day of school.

AI:
Sure! I've prepared a shopping list for you:
- Backpack
- Notebooks
- Pens
- Pencils
- Eraser
- Geometry Box
- Water Bottle
- Lunch Box
- School ID Card Holder
```

### 🛍️ Automatic Cart Generation

The system converts the user's requirement into a structured list of products and prepares the shopping cart automatically.

### 🧠 Intent-Based Product Recommendations

The AI understands the context behind a request rather than simply matching keywords.

For example:

```text
"Essentials for a college presentation"
```

can result in recommendations such as:

* Notebook
* Presentation folder
* USB drive
* Pens
* Sticky notes

### 🔄 Conversational Interaction

Users can refine their requirements through follow-up messages.

```text
User:
I need everything for my first day of school.

AI:
I've prepared the essentials.

User:
Remove the lunch box and add a water bottle.

AI:
Done. Your cart has been updated.
```

### 🛒 Dynamic Shopping Cart

Products can be added, removed, or modified based on conversational instructions.

---

# 🏗️ System Architecture

```text
                   ┌─────────────────────┐
                   │       User          │
                   └──────────┬──────────┘
                              │
                              ▼
                   ┌─────────────────────┐
                   │  HTML / CSS / JS    │
                   │     Frontend        │
                   └──────────┬──────────┘
                              │
                         REST API
                              │
                              ▼
                   ┌─────────────────────┐
                   │    Spring Boot      │
                   │      Backend        │
                   └──────────┬──────────┘
                              │
                  ┌───────────┴───────────┐
                  ▼                       ▼
        ┌──────────────────┐    ┌──────────────────┐
        │   Spring AI      │    │   H2 Database    │
        └────────┬─────────┘    └──────────────────┘
                 │
                 ▼
        ┌──────────────────┐
        │      Ollama      │
        │    Local LLM     │
        └──────────────────┘
```

---

# 🛠️ Tech Stack

## Backend

* **Java**
* **Spring Boot**
* **Spring AI**
* **REST APIs**
* **Maven**

## AI

* **Ollama**
* **Large Language Model (LLM)**
* Natural Language Understanding
* Context-aware recommendations

## Database

* **H2 Database**
* **JPA / Hibernate**

## Frontend

* **HTML5**
* **CSS3**
* **JavaScript**
* REST API integration

## Development & Deployment

* **Git**
* **GitHub**
* **Docker**

---



# 🚀 How It Works

### 1. User Provides a Requirement

The user describes what they need conversationally.

```text
"I need all essentials for going to my first day of school."
```

### 2. Request is Sent to the Backend

The frontend sends the user's message to the Spring Boot REST API.

```text
POST /api/v1/chat/message
```

### 3. AI Processes the Request

Spring AI communicates with the locally running Ollama model to understand the user's intent and determine the relevant products.

### 4. Products are Identified

The system converts the AI response into a structured shopping requirement.

### 5. Cart is Generated

The identified products are added to the user's shopping cart.

### 6. User Can Refine the Cart

Users can continue the conversation:

```text
"Remove the geometry box."

"Add a blue water bottle."

"I also need something for lunch."
```

The cart can then be updated accordingly.

---

# 🔌 API

### Send Chat Message

```http
POST /api/v1/chat/message
```

Example request:

```json
{
  "sessionId": "user-123",
  "message": "I need everything for my first day of school"
}
```

The backend processes the request and returns an AI-generated response.

The application uses H2 for development and Ollama as the local AI model provider.

---

# 🐳 Running with Docker

Build and start the application using:

```bash
docker compose up --build
```

Once the containers are running:

```text
Backend:
http://localhost:8080

Frontend:
http://localhost:5173
```

---

# 💻 Running Locally

## Backend

Navigate to the backend directory:

```bash
cd backend
```

Run the Spring Boot application:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

---

## Frontend

Open the frontend and serve it using a local development server.

The frontend communicates with the backend through the REST API.

---

# 🤖 Ollama Setup

Install Ollama and make sure the required model is available locally.

Verify Ollama is running:

```bash
ollama list
```

Run the required model:

```bash
ollama run <model-name>
```

The Spring AI backend then communicates with the local Ollama instance.

---

The core idea remains the same:

```text
Natural Language
       ↓
AI Understanding
       ↓
Product Identification
       ↓
Shopping List
       ↓
Cart Generation
```

---

# 🔐 Design Considerations

* RESTful backend architecture
* Separation of frontend and backend
* AI-powered natural-language interaction
* Local LLM inference through Ollama
* Persistent product/cart data through database integration
* Session-based conversational interaction
* Containerized deployment using Docker

---

# 📈 Future Improvements

* Product catalog integration
* Real-time product search
* Price comparison
* User authentication
* Persistent shopping history
* Personalized recommendations
* Multiple shopping sessions
* Product images and metadata
* Payment gateway integration
* Cloud-based LLM support
* Production database such as PostgreSQL
* Recommendation ranking based on user preferences

---

# 👩‍💻 Author

**Priyanshi**

Built as a full-stack AI application exploring the integration of:

**Java + Spring Boot + Spring AI + Ollama + REST APIs + H2 + HTML/CSS/JavaScript + Docker**

---

## ⭐ Project Highlights

> **Describe what you need. Let AI build your cart.**

The project demonstrates how conversational AI can be integrated with a backend application to transform a simple natural-language requirement into an actionable shopping experience.
 ## Screen Shot
<img width="1600" height="830" alt="WhatsApp Image 2026-08-19 at 10 44 08 PM" src="https://github.com/user-attachments/assets/fcc74c6b-2331-482c-b794-74cc560f8227" />

 
