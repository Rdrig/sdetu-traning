package Basics;

public class Strings {

	public static void main(String[] args) {
		String bookTitle;
		String wordChoise = "Ring";
		bookTitle = "The Lord of the Rings";
		
		if (bookTitle.contains(wordChoise)) {
			System.out.println("The book contains the word Ring");
		}
		
		String browser = "Chrome";
		if (browser.equalsIgnoreCase("chrome")){
			System.out.println("The browser is chrome");
		}
		
		String firstName = "Tim";
		String lastName = "Short";
		String SSN = "200004901";
		
		System.out.println("There are " + SSN.length() + " digits in your SSN");
		
		//Print the initials plus the last 4 digits of SSN
		System.out.println(firstName.substring(0, 1));
		System.out.println(lastName.substring(0, 1));
		System.out.println(SSN.substring(5));
	}

}
