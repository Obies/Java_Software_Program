package calculatingAnAverage;
import java.util.Scanner;

public class AverageCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter the first mark: ");
		int mark1 = input.nextInt();
		
		System.out.println("Please enter the second mark: ");
		int mark2 = input.nextInt();
		
		System.out.println("Please enter the third mark: ");
		int mark3 = input.nextInt();
		
		//Calculates the average
		double average = (mark1 + mark2 + mark3) / 3;
		System.out.println("Your average is " + average +"%");
	}

}
