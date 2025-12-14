# Simple Banking Application

Welcome to the Simple Banking Application! This is a beginner-friendly Java project that simulates a basic banking system. It runs entirely in your terminal (console).

## 🚀 Features


```aiignore

.
├── Main.java
├── models
│   ├── Account.java
│   ├── enums
│   │   ├── AccountType.java
│   │   └── UserRole.java
│   └── User.java
├── repository
│   ├── AccountRepository.java
│   ├── DataBase.java
│   ├── InMemoryAccountRepository.java
│   ├── InMemoryUserRepository.java
│   └── UserRepository.java
├── service
│   ├── AccountServiceImpl.java
│   ├── AccountService.java
│   ├── AuthServiceImpl.java
│   ├── AuthService.java
│   ├── BasicUserService.java
│   └── UserService.java
└── view
    └── ConsoleUI.java

```

### For Administrators
*   **Manage Users**: Create, view, update, and delete users.
*   **Manage Accounts**: Create accounts for specific users and delete them if needed.
*   **View All**: See a list of all users system-wide.

### For Users
*   **View Accounts**: Check your account details and current balance.
*   **Transactions**: Deposit and withdraw money securely.
*   **Create Account**: Open new savings or current accounts.

## 🛠️ How it Works
The application uses **In-Memory Storage**. This means all your data (users, accounts, balances) is stored in the computer's RAM while the app is running.
> **Note**: If you close the application, all data will be reset.

## 🏁 Getting Started

### Prerequisites
*   You need **Java** installed on your computer.

### How to Run

1.  **Open your Terminal** (Command Prompt or Shell).
2.  **Navigate** to the project folder.
3.  **Compile** the code:
    ```bash
    javac -d out -sourcepath src src/Main.java
    ```
4.  **Run** the application:
    ```bash
    java -cp out Main
    ```

## 🔑 Default Credentials
To start managing the system, use the built-in Admin account:

*   **Email**: `yogesh@gmail.com`
*   **Password**: `123456789`

## 📂 Project Structure
*   `src/Main.java`: The starting point of the app.
*   `src/models`: Basics like `User` and `Account`.
*   `src/service`: The logic (calculations, checks, creating things).
*   `src/repository`: Handles storing data.
*   `src/view`: The interface you see in the terminal.

Enjoy banking! 🏦


