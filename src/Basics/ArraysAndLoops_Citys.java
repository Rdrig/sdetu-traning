package Basics;

public class ArraysAndLoops_Citys {

	public static void main(String[] args) {
		// Declare and define an array
		String[] citys = {"New York", "San Fransisco", "Miami", "Dallas"};
		System.out.println(citys[0]);
		System.out.println(citys[1]);
		System.out.println(citys[2]);
		System.out.println(citys[3]);
		
		// Declare array
		String[] contries;
		
		// Define array
		contries = new String[3];
		contries[0] = "USA";
		contries[1] = "Canada";
		contries[2] = "UK";
		System.out.println(contries[2]);
		
		System.out.println("*******************************");
		
		// Declare the array
		String[] states = new String[5];
		states[0] = "california";
		states[1] = "Ohio";
		states[2] = "New Jersy";
		states[3] = "Texas";
		states[4] = "Utah";

		// Do loop enters the loop then tests condition
		int i = 0;
		do {
			System.out.println(states[i]);
			i ++;
		} while (i < 5);
		
		// While loop tests condition first then enters loop
		int n = 0;
		boolean stateFound = false;
		while(!stateFound) {
			String state = states[n];
			if ( state == "Texas") {
				System.out.println("STATE FOUND!");
				stateFound = true;
			}
			System.out.println("State at " + n + ": " + states[n]);
			n++;
		}
		
		System.out.println("\nPRINTING WITH FOR LOOP");
		// For loop, best structure for iterating through an array
		for (int x = 0; x < 5; x++ ) {
			System.out.println(states[x]);
		}
	}

}
