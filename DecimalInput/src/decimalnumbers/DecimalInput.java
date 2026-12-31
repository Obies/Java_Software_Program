package decimalnumbers;
import java.util.Locale;
import java.util.Scanner;

public class DecimalInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//the method ".usLocale" is used to ensure the error InputMismatchException does not 
		//appear when the output of data type double is given back to the screen
		Scanner input = new Scanner(System.in).useLocale(Locale.US);
		
		System.out.println("Please enter your average mark: ");
		double average = input.nextDouble();
		
		System.out.println("The average mark you receive is: " + average);
	}

}
