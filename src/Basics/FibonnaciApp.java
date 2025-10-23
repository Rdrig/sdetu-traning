package Basics;

public class FibonnaciApp {
	public static void main(String[] args) {
		//Fibonnacci number is defined by the 2 previous fibonnacci numbers
		//fib(0) = 0
		//fib(1) = 1
		//fib(2) = fib(0) + fib(1) = 0 + 1 = 1
		//fib(3) = fib(1) + fib(2) = 1 + 1 = 2
		
		//System.out.println(fibo(5));
		System.out.println(fib(9));
		System.out.println(myFib(9));
	}
	
	//HIS CODE (MASTER) ****************
		public static int fib(int n) {
			if (n == 0) {
				return 0;
			}
			else if (n == 1) {
				return 1;
			}
			return (fib(n-1) + fib(n-2));
		}
	// *********************************
	
	//MY CODE *************************
	public static int myFib(int num) {
		int[] fib = {0, 1, 0};
		int n = 0;
		int num1 = num;
		do {
			fib[2] = fib[0] + fib[1];
			if(num > 2) {
				fib[0] = fib[1];
				fib[1] = fib[2];
				num1 = 0;
			}
			n++;
		}while (n < num);
		return fib[num1];
	}
	//********************************
	
}
