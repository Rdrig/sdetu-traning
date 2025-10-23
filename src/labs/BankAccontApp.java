package labs;

public class BankAccontApp {

	public static void main(String[] args) {
		BankAccount acc1 = new BankAccount("232525900", 1000);
		//BankAccount acc2 = new BankAccount("541453164",2500);
		//BankAccount acc3 = new BankAccount("456881687, 2000");

		acc1.setName("Jay");
		System.out.println(acc1.getName());
		acc1.makeDeposit(500);
		acc1.makeDeposit(600);
		acc1.payBill(1000);
		acc1.accrue();
		System.out.println(acc1.toString());
	}
}

class BankAccount  implements IInterest{
	//Properties of bank account
	private static int ID = 1000;   // Internal ID
	private String accountNumber;   // = ID + 2 random numbers + first 2 of SSN
	private static final String routingNumber = "6168610401"; 
	private String name;
	private String SSN;
	private double balance;
	
	// Constructor
	public BankAccount(String ssn, double initDeposit) {
		// System.out.println("New account created");
		balance = initDeposit;
		this.SSN = ssn;
		ID++;
		setAccountNumber();
		// System.out.println(ID);
	}
	
	private void setAccountNumber() {
		int random = (int) (Math.random() * 100); 
		accountNumber = ID + "" +  random + SSN.substring(0, 2);
		System.out.println("Your account number: " + accountNumber);
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void payBill(double amount) {
		balance -= amount;
		System.out.println("Paying bill: " + amount);
		showBalance();
	}
	
	public void makeDeposit(double amount) {
		balance += amount;
		System.out.println("Making deposit: " + amount);
		showBalance();
	}
	
	public void showBalance() {
		System.out.println("Balance: $" + balance);
	}
	
	public void accrueInterest() {
		
	}

	@Override
	public void accrue() {
		balance *= (1 + rate/100);
		showBalance();		
	}
	
	@Override
	public String toString() {
		return "[Name: " + name + "]\n[Account Number: " + accountNumber + "]\n[Rounting Number: " + routingNumber + "]\n[Balance: $" + balance + "]";
	}
}
	

