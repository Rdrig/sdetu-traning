package OOP;

public class BankAccountApp {

	public static void main(String[] args) {
		// Creating a new bank account >> When you see "Create a new" think instantiate an object
		
		BankAccount acc1 = new BankAccount();
		
		//acc1.name = "Roger Hue";		
		//with Encapsulation : public API methods
		acc1.setName("Roger Hue");
		System.out.println(acc1.getName());
		acc1.setSsn("1654166305");
		System.out.println("SSN: " + acc1.getSsn());
		
		acc1.accountNumber = "01689453";
		acc1.balance = 1000;
		acc1.setRate();
		acc1.increaseRate();
		
		/*
		acc1.deposit(500);
		acc1.deposit(500);
		acc1.deposit(500);
		acc1.withdraw(2000);
		*/
		
		// Polymophism through overriding
		System.out.println(acc1.toString());
		
		
		// Polymorphism through overloading
		BankAccount acc2 = new BankAccount("Checking account");
		acc2.accountNumber = "01689453";
		
		BankAccount acc3 = new BankAccount("Savings Account", 5000);
		acc3.accountNumber = "01689453";
		
		/*
		acc3.checkBalance();
		
		
		// Demo for inheritance
		CDAccount cd1 = new CDAccount();
		cd1.balance = 3000;
		cd1.interestRate = "4.5";
		cd1.name = "Ivan";
		cd1.accountType = "CD Account";
		System.out.println(cd1.toString());
		cd1.compound();
		*/
		}

}
