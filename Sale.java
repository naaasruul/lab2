package lab2_test;

import java.util.Scanner;

public class Sale {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter Price: ");
		double price = scanner.nextDouble();
		
		System.out.println("Enter Discount Percentage: ");
		int discount_perc = scanner.nextInt();
		
		
		double sale = price * (100 - discount_perc) / 100;
		
		System.out.println("Total Sales: RM" + sale);
	}
}
