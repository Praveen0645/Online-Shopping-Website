# Online Shop - Technology Stack

## 🖥️ BACKEND (Server-Side)

### Java
- **Purpose**: Programming language - puri application likhi gayi hai Java mein
- **Version**: Java 21

### Spring Boot 4.0.5
- **Purpose**: Framework jo server banata hai aur requests handle karta hai
- **Use**: Login, Cart, Orders, Products - sab kuch handle karta hai

### Spring Data JPA
- **Purpose**: Database se data uthane/dalne ke liye
- **Use**: Users, Products, Orders - sab data database mein store/retrieve karte hain

---

## 🗄️ DATABASE

### MySQL
- **Purpose**: Data store karna - sabke accounts, products, orders sab yaha stored hote hain
- **Use**: User info, Product details, Cart items, Orders

### H2 Database
- **Purpose**: Development aur testing ke time use hota hai (localhost pe testing)

---

## 🎨 FRONTEND (User Interface)

### HTML
- **Purpose**: Web pages ka structure banana
- **Use**: deals.html, home.html, login.html, cart.html, product.html, order.html, sign.html
- **Files**: 8 HTML pages hain

### CSS (Tailwind)
- **Purpose**: Design aur styling - colors, fonts, layout, responsive design
- **Use**: Beautiful UI banane ke liye
- **Library**: Tailwind CSS CDN se ati hai

### JavaScript
- **Purpose**: Interactive features - clicks, toggles, validations
- **Use**: Login page mein password show/hide button (eye icon)
- **Amount**: Bahut kam - sirf ek function hai!

### Thymeleaf
- **Purpose**: Dynamic HTML - server se data aata hai aur HTML mein daal deta hai
- **Use**: Product list, Cart items, User name - ye sab dynamic hote hain

---

## 🔧 BUILD TOOL

### Maven
- **Purpose**: Code ko compile karna aur dependencies manage karna
- **Use**: `mvn clean build` se application build hota hai

---

## 📊 SIMPLE BREAKDOWN

```
USER (Browser)
    ↓
HTML/CSS/JavaScript (Frontend)
    ↓
Thymeleaf (Dynamic Content)
    ↓
Spring Boot (Backend Server)
    ↓
Java Logic (Business)
    ↓
Spring Data JPA (Database Access)
    ↓
MySQL (Data Storage)
```

---

## ✅ SUMMARY

| Layer | Technology | Purpose |
|-------|-----------|---------|
| **Presentation** | HTML, CSS, Thymeleaf | User Interface - jo user dekh raha hai |
| **Interactivity** | JavaScript | Button clicks, Form validations |
| **Business Logic** | Java, Spring Boot | Application ka core logic |
| **Data Access** | Spring Data JPA | Database se data uthana-dalna |
| **Storage** | MySQL | Sabka data save karna |
| **Build** | Maven | Code compile karna |
