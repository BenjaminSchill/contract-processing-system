# Contract Processing System

A professional Java console application designed to automate contract installment processing using Object-Oriented Programming (OOP) principles, Interfaces, and Dependency Injection.

## 🚀 Key Features & Concepts Applied
- **Dependency Injection & Inversion of Control (IoC):** The service layer communicates strictly via the `OnlinePaymentService` interface, decoupling the business logic from specific payment providers (such as PayPal).
- **Custom Exception Handling:** Includes a robust validation system using a custom `BusinessException` to guard business rules and guarantee valid data input (e.g., preventing negative values or empty fields).
- **Modern Java Date-Time API:** Utilizes `LocalDate` and `DateTimeFormatter` for seamless and professional date calculations (handling leap years and month transitions automatically).
- **Resource Management:** Implements the `try-with-resources` pattern for automated scanner resource allocation and memory leak protection.
- **Clean Code & Industry Standards:** Adheres to strict corporate standards including static constants in `SNAKE_CASE`, uniform naming conventions, and generic type isolation via Git policies.

## 🛠️ Architecture Overview

```text
src/
├── application/
│   └── Program.java             # Entry point, user interaction & multi-catch validation
├── model/
│   ├── entities/
│   │   ├── Contract.java        # Main business entity managing payment records
│   │   └── Installment.java     # Representation of an individual installment with toString override
│   ├── exceptions/
│   │   └── BusinessException.java # Custom runtime exception for domain rule violations
│   └── services/
│       ├── OnlinePaymentService.java # Strategy interface for payment processing
│       ├── PaypalService.java   # Concrete PayPal implementation (1% interest, 2% fee)
│       └── ContractService.java # Core engine responsible for calculating installments loop
```

## ⚙️ How It Works (Example)

The application prompts the user for contract details and partitions the total price across the requested months, accumulating a progressive 1% simple interest per month plus a flat 2% payment fee on each installment:

```text
Enter the contract details: 
Number: 8028
Date (DD/MM/YYYY): 25/06/2018
Contract value: 600.00
Enter the number of installments: 3

Installments:
25/07/2018 - 206.04
25/08/2018 - 208.08
25/09/2018 - 210.12
```

## 🔧 Technologies Used
- **Java 17/21+**
- **Git & GitHub Best Practices** (Optimized `.gitignore` tracking only `.java` source code)
