package lab2_test;
import java.util.Scanner;

public class Bmi {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Weight: ");
		double weight = scanner.nextDouble();
		
		System.out.print("Enter Height: ");
		double height = scanner.nextDouble();
		
		double result = weight / (height * height);
		
		System.out.println(result);
				
	}
}
