package lab2_test;

import java.util.Scanner;

public class Average {
	public static void main(String[] args) {
			
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Insert Number 1: ");
		int number1 = scanner.nextInt();
		
		System.out.println("Insert Number 2: ");
		int number2 = scanner.nextInt();
		
		System.out.println("Insert Number 3: ");
		int number3 = scanner.nextInt();

		double average = (number1 + number2 + number3) / 3;
			
		
		System.out.println(average);
		}
}
