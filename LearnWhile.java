package lab2_test;
import java.util.Scanner;
public class LearnWhile {

	public static void main(String[] Args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter Number: ");
		int num = input.nextInt();
		int sum = 0;
		
		while(num != 0) {
			sum = sum + num;
			System.out.println("Total now: "+sum);
			
			System.out.println("Enter number: ");
			num = input.nextInt();
		}
		
		System.out.println("End Calculate");
		System.out.println("Total Sum " + sum);
		
		input.close();
	}
}
