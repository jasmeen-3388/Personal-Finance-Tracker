
# Personal Finance Tracker

A console-based Java application that helps users manage their personal finances by recording income and expenses and viewing monthly financial summaries.

## Features

- Add income with amount, category, and month.
- Add expenses with amount, category, month, and description.
- View monthly income, expenses, and balance.
- View expense summaries category-wise.
- Menu-driven console interface.
- Input validation for amounts, months, and menu choices.
- Exception handling for invalid user input.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- ArrayList
- HashMap
- Exception Handling

## OOP Concepts Demonstrated

1. **Encapsulation:** Transaction data members are declared private and accessed through getter methods.
2. **Abstraction:** Transaction is an abstract class that defines the common structure of transactions.
3. **Inheritance:** Income and Expense classes inherit from the Transaction class.
4. **Polymorphism:** The getType() method is overridden in Income and Expense classes.

## Project Structure

```text
Personal-Finance-Tracker/
│
├── Main.java
├── FinanceTracker.java
├── Transaction.java
├── Income.java
├── Expense.java
└── README.md
```

## How to Run the Project

### Prerequisites

- Java JDK installed.
- A terminal or command prompt.

### Steps

1. Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Navigate to the project directory:

```bash
cd Personal-Finance-Tracker
```

3. Compile all Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java Main
```

## Application Menu

```text
=== Personal Finance Tracker ===
1. Add income
2. Add expense
3. View monthly summary
4. Exit

Choose an option:
```

## Input Validation

- Amounts must be positive and finite numbers.
- Month must follow the YYYY-MM format.
- Invalid menu and category choices are rejected.
- Expense descriptions cannot be empty.
- Invalid numeric input is handled using exception handling.

## Data Storage

The application uses Java collections such as ArrayList and HashMap to store and organize transactions.

**Note:** Data is stored in memory and is lost when the application exits. The current version does not use a database or file-based storage.



Developed as a Java Object-Oriented Programming project.
