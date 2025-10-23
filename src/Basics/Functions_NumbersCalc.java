package Basics;

public class Functions_NumbersCalc {
	
	static void printName()
	{
		System.out.println("My name is Tim");
	}

	static void addNumbers(int a, int b) {
		//This function will add two numbers
		int sum = a + b;
		System.out.println("The sum of numbers " + a + " and " + b + " is " + sum);
	}
	
	static int multiplyNumbers(int numA, int numB) {
		int product = numA * numB;
		addNumbers(product, product);
		return product;
	}
	
	public static void main(String[] args){
		System.out.println("Programing is starting...");
		int a = 10;
		int b = 20;
		printName();
		addNumbers(a, b);
		int product = multiplyNumbers(a, b);
		System.out.println("The product of " + a + " and " + b + " is " + product);
		
	}
}
