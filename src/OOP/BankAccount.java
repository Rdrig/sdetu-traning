package OOP;

public class BankAccount implements IRate{
	//Define variables
	String accountNumber;
	
	// static >> belongs to the CLASS not the object instance
	// final >> constant (often static final)
	private static final String routingNumber = "013546";
	
	// Instance variables
	private String name;
	private String ssn; //Social Security Number
	String accountType;
	double balance = 0;
	
	//Constructor definitions| unique methods
		// 1. They are used to define / setup / initialize properties of an object
		// 2. Constructors are IMPLICITLY called upon instantiation (creation of an object)
		// 3. The same name as the Class itself
		// 4. Constructors have NO return type (not void, not int, nothing)
	BankAccount(){
		System.out.println("NEW ACCOUNT CREATED");
	}
	
	// Overloading: call new method name with different arguments
	BankAccount(String accountType){
		System.out.println("NEW ACCOUNT: " + accountType);
	}
	
	BankAccount(String accountType, double initDeposit){
		// initDeposit, accountType, msg are all local variables
		System.out.println("NEW ACCOUNT: " + accountType);
		System.out.println("INITIAL DEPOSIT: $" + initDeposit);
		String msg = null;
		if (initDeposit < 100) {
			msg = "ERROR: Minimum deposit must be at leat $1,000";
			System.out.println(msg);
		} else {
			msg = "Thanks for your initial deposit of $" + initDeposit;
		}
		System.out.println(msg);
		balance += initDeposit;
	}
	
	//Interface methods
	public void setRate() {
		System.out.println("Setting rate");
	}
	
	public void increaseRate() {
		System.out.println("Increasing rate");
	}
	
	//Getters / Setters
	
	// Allow the user to define the name
	public void setName(String name) {
		this.name = "Mr." + name;
	}
	
	public String getName() {
		return name;
	}
		
	public String getSsn() {
		return ssn;
	}
	public void setSsn(String ssn) {
		this.ssn = ssn;
	}
	// Define methods
	public void deposit(double amount) {
		balance += amount;
		showActivity("DEPOSIT");
	}
	
	void withdraw(double withdraw) {
		balance -= withdraw;
		showActivity("WHITDRAW"); 
	}
	
	// Private : can only be called from within the class
	private void showActivity(String activity) {
		System.out.println("Your recent transaction: " + activity);
		System.out.println("YOUR BALANCE IS: $" + balance);
	}
	
	void checkBalance() {
		System.out.println("Balance: $" + balance);		
	}
	
	void getStatus() {
		
	}
	
	@Override
	public String toString() {
		return "{" + name + ", ACCOUNT: " + accountNumber + ", ROUTING: " + routingNumber + ", BALANCE: $" + balance + "}";
	}
	
}
