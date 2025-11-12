package lab2_test;
import java.util.Scanner;

public class WeightConverter {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter Pound: ");
		double pound_num = scanner.nextDouble(); 
		final double result = pound_num * 0.45359;
		
		System.out.println("Pound to KG: " + result + "KG");
	}
}
