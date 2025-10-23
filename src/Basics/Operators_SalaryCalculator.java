package Basics;

public class Operators_SalaryCalculator {
	public static void main(String[] args){
		//Let's create a variable to define our career
		
		//Declare a variable
		String carear;
		System.out.println("Program is starting");
		
		//Defined a variable
		carear = "Software Developer";
		System.out.println("My carear is: " + carear);
		
		//Declare & Define
		int hoursperweek = 40;
		int weeksperyear = 50;
		double rate = 42.5;
		carear = "Web Developer";
		
		double salary = hoursperweek * weeksperyear * rate;
		System.out.println("My salary as a " + carear + " at the rate of " + rate + " per hour is $" + salary + " per year");
		
		
		//Compute our annual salary
		//rate * hoursPerWeek * weeksPerYear
}
}
