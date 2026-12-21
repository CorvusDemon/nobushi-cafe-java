# Nobushi — Cafe Management System

**Nobushi** is a Java console application for managing a cafe or restaurant. It supports both customers (guests and loyalty members) and administrators, covering everything from browsing the menu and placing orders to generating sales reports.

> **Note:** The console UI prompts and menu items in the Java source code are written in Polish.

---

## 🚀 Key Features

### For Customers & Guests
- Browse the menu organized by category (food, drinks, desserts)
- Place orders with itemized totals
- Loyalty card system with automatic point accumulation
- Tiered loyalty discounts based on accumulated points (`5%`, `10%`, `15%`)

### For Administrators
- Full menu management (add, edit, and remove menu items)
- Registered loyalty customer database management
- Sales report generation
- Password-protected admin panel

---

## 🛠️ Project Structure

| File in `src/` | Role |
|---|---|
| `KawiarniaApp.java` | Main entry point and interactive console menu loop |
| `Administrator.java` | Administrator panel logic |
| `Menu.java` | Menu catalog management |
| `PozycjaMenu.java` | Base class for menu items |
| `PozycjaJedzenie.java` | Food item specialization |
| `PozycjaNapoj.java` | Beverage item specialization |
| `PozycjaDeser.java` | Dessert item specialization |
| `Klient.java` | Customer & loyalty card model |
| `BazaKlientow.java` | Persistence layer for registered loyalty customers |
| `Zamowienie.java` | Order cart and checkout processing |
| `RaportSprzedazy.java` | Sales statistics and reporting |
| `Data/klienci.txt` | Text storage file for registered customers |

---

## 📁 Data Storage

- Registered customer records are persisted to `src/Data/klienci.txt` (resolved relative to `Data/klienci.txt` when launched from `src/`).
- The menu is stored in memory during runtime.

---

## ▶️ How to Run

1. Make sure you have a Java Development Kit (JDK) installed.
2. Navigate to `src/` and compile all `.java` files:

```bash
cd src
javac *.java
```

3. Run the main class:

```bash
java KawiarniaApp
```

---

## 🔐 Demo Admin Credentials

- **Login:** `admin`
- **Password:** `nobushi123`

---

## 📊 Sales Reports

Administrators can generate sales summaries including:
- Total number of completed orders
- Total gross and net revenue
- Total discounts applied
- Average order value

---

This project demonstrates object-oriented programming, inheritance, file I/O, and console UI design in Java.

## 📄 License

Licensed under the [MIT License](./LICENSE).
