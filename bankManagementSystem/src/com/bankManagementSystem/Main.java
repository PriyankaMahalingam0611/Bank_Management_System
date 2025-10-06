package com.bankManagementSystem;
import java.util.*;
abstract class Person{
	protected String id;
	protected String name;
	protected String email;
	protected String phone;
	
	public Person(String id, String name, String email, String phone) {
	    this.id = id;
	    this.name = name;
	    this.email = email;
	    this.phone = phone;
	}
	
	public abstract void displayDetails();
}

interface BankOperations{
	void deposit(double amount);
	void withdraw(double amount);
	void checkBalance();
}

class Account{
	private String accountNumber;
	private double balance;
	
	public Account(String accountNumber){
		this.accountNumber = accountNumber;
		this.balance = 0.0;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public boolean withdraw(double amount) {
		if(amount<balance) {
			balance -= amount;
			return true;
		}
		else {
			return false;
		}
	}
}

class Customer extends Person implements BankOperations{
	private String pin;
	private Account account;
	
	public Customer(String id,String pin,String name,String email,String phone,Account account) {
		super(id,name,email,phone);
		this.id = id;
		this.pin = pin;
		this.account = account;
	}
	
	public boolean login(String id,String pin) {
		return this.id.equals(id) && this.pin.equals(pin);
	}
	
	public void deposit(double amount) {
		account.deposit(amount);
		System.out.println("Deposit successful ");
	}
	
	public void withdraw(double amount) {
		if(account.withdraw(amount)) {
			System.out.println("Withdrawal successful");
		}
		else {
			System.out.println("Withdrawal unsuccessful");
		}
	}
	
	public void transfer(Customer receiver,double amount) {
		if(account.withdraw(amount)) {
			receiver.deposit(amount);
			System.out.println("Transfer successful");
		}
		else {
			System.out.println("Transfer unsuccessful");
		}
	}
	
	public void checkBalance() {
		System.out.println("The available balance is " + account.getBalance());
	}
	
	public String getCustomerId() {
		return id;
	}
	
	 public void displayDetails() {
	        System.out.println("Customer ID: " + id);
	        System.out.println("Name: " + name);
	        System.out.println("Email: " + email);
	        System.out.println("Phone: " + phone);
	        System.out.println("Account Number: " + account.getAccountNumber());
	        System.out.println("Balance: Rs." + account.getBalance());
	        System.out.println();
	    }
	
}

class Employee extends Person{
	public Employee(String id, String name, String email, String phone) {
        super(id, name, email, phone);
    }
	
	public void createCustomer(ArrayList<Customer> customers, Scanner sc) {
        System.out.print("Enter Customer ID: ");
        String cid = sc.next();
        System.out.print("Enter PIN: ");
        String pin = sc.next();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Account Number: ");
        String accNum = sc.next();

        Customer c = new Customer(cid, pin, name, email, phone, new Account(accNum));
        customers.add(c);
        System.out.println("Customer created successfully.");
    }
	
	public void viewCustomers(ArrayList<Customer> customers) {
        for (Customer c : customers) {
            c.displayDetails();
        }
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println();
    }
}

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Customer> customers = new ArrayList<>();
		Employee emp = new Employee("E001", "Admin", "admin@bank.com", "9999999999");

        // Dummy Data
        customers.add(new Customer("C001", "1234", "Priya", "priya@mail.com", "9876543210", new Account("A001")));

        while (true) {
            System.out.println("\n BANK MANAGEMENT SYSTEM");
            System.out.println("1. Employee Login \n 2. Customer Login \n 3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    boolean backEmp = false;
                    while (!backEmp) {
                        System.out.println("\n Employee Menu");
                        System.out.println("1. Create Customer \n 2. View Customers \n 3. Back");
                        System.out.println("Choose an option : ");
                        int eChoice = sc.nextInt();
                        switch (eChoice) {
                            case 1: emp.createCustomer(customers, sc); break;
                            case 2: emp.viewCustomers(customers); break;
                            case 3: backEmp = true; break;
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter Customer ID: ");
                    String cid = sc.next();
                    System.out.print("Enter PIN: ");
                    String pin = sc.next();
                    Customer current = null;
                    for (Customer c : customers) {
                        if (c.login(cid, pin)) {
                            current = c;
                            break;
                        }
                    }
                    if (current != null) {
                        boolean backCust = false;
                        while (!backCust) {
                            System.out.println("\n Customer Menu");
                            System.out.println("1. Deposit \n 2. Withdraw \n 3. Transfer \n 4. Check Balance \n 5. Logout");
                            System.out.println("Choose an option : ");
                            int cChoice = sc.nextInt();
                            switch (cChoice) {
                                case 1:
                                    System.out.print("Enter amount to deposit: ");
                                    double dAmt = sc.nextDouble();
                                    current.deposit(dAmt);
                                    break;
                                case 2:
                                    System.out.print("Enter amount to withdraw: ");
                                    double wAmt = sc.nextDouble();
                                    current.withdraw(wAmt);
                                    break;
                                case 3:
                                    System.out.print("Enter receiver ID: ");
                                    String rid = sc.next();
                                    Customer receiver = null;
                                    for (Customer c : customers) {
                                        if (c.getCustomerId().equals(rid)) {
                                            receiver = c;
                                            break;
                                        }
                                    }
                                    if (receiver != null) {
                                        System.out.print("Enter amount to transfer: ");
                                        double tAmt = sc.nextDouble();
                                        current.transfer(receiver, tAmt);
                                    } 
                                    else {
                                        System.out.println("Receiver not found.");
                                    }
                                    break;
                                case 4: current.checkBalance(); 
                                		break;
                                case 5: backCust = true; 
                                		break;
                            }
                        }
                    } 
                    else {
                        System.out.println("Invalid login credentials.");
                    }
                    break;
                case 3:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    return;
            }
        }

	}

}
