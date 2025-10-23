package Basics;

public class Challenge_Factorial {
	public static void main(String[] arg) {
		System.out.println(factorial(5));
	}
	
	public static int factorial(int num) {
		if (num == 0) {
			return 1;
		}
		return (factorial(num-1) * num);
	}
}
