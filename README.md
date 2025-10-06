🏦 Bank Management System (Java)

A Java-based console application that simulates a simple banking system, allowing employees to manage customers and customers to perform essential banking operations such as deposits, withdrawals, balance checks, and fund transfers.

🚀 Features
👨‍💼 Employee Features

➕ Create Customer: Add new customer accounts with details like name, email, phone, and account number.

👀 View Customers: Display complete customer details and their account balances.

👩‍💳 Customer Features

🔐 Login System: Secure login using customer ID and PIN.

💰 Deposit Money: Add funds to the customer’s account.

💸 Withdraw Money: Withdraw funds if sufficient balance is available.

🔄 Transfer Money: Transfer funds to another registered customer.

💼 Check Balance: View the current account balance.

🚪 Logout: Securely exit the customer session.

🧱 Object-Oriented Design

The project demonstrates key OOP concepts in Java:

Concept	Implementation
Abstraction	Person abstract class defines common attributes and methods.
Encapsulation	Account class keeps balance and account details private.
Inheritance	Customer and Employee classes extend the Person class.
Polymorphism	Overridden methods like displayDetails() in subclasses.
Interface	BankOperations interface defines essential banking methods.
🗂️ Project Structure
com.bankManagementSystem/
│
├── Person.java           # Abstract class for common attributes
├── BankOperations.java   # Interface for customer operations
├── Account.java          # Handles deposits, withdrawals, balance
├── Customer.java         # Extends Person & implements BankOperations
├── Employee.java         # Extends Person and manages customers
└── Main.java             # Entry point (menu-driven system)

⚙️ How It Works
🧩 Employee Login

Choose “Employee Login” from the main menu.

Create or view customers.

Each new customer has:

ID, PIN, Name, Email, Phone, and Account Number.

🧑‍💻 Customer Login

Choose “Customer Login” from the main menu.

Enter valid Customer ID and PIN.

Perform actions like:

Deposit

Withdraw

Transfer funds

Check balance

🧪 Sample Output
BANK MANAGEMENT SYSTEM
1. Employee Login
2. Customer Login
3. Exit

Choose an option: 2
Enter Customer ID: C001
Enter PIN: 1234

Customer Menu
1. Deposit
2. Withdraw
3. Transfer
4. Check Balance
5. Logout

🛠️ Technologies Used

Language: Java

Concepts: OOP, Abstraction, Encapsulation, Inheritance, Polymorphism, Interface

Collections: ArrayList

Input: Scanner Class

🧑‍🎓 Author

Priyanka Mahalingam ✨
💬 Passionate about building Java-based applications and exploring OOP design principles.

💡 Future Enhancements

🧾 Add transaction history for each customer.

🔒 Encrypt customer PINs for security.

💻 Add GUI using JavaFX or Swing.

🗃️ Connect with a database (MySQL) for persistent data storage.
