package lab2_test;

import java.util.Scanner;

public class Ticket {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int price;
		String parkName;
		System.out.println("Enter Age: ");
		int age = scanner.nextInt();

		System.out.println("Choose Park Type: ");

		System.out.println("1. Theme Park: ");
		System.out.println("2. Water Park: ");
		System.out.println("2. Both Park: ");

		int parkType = scanner.nextInt();

		if (age >= 55) {
			if (parkType == 1) {
				price = 10;
			} else if (parkType == 2) {
				price = 15;
			} else {
				price = 20;
			}
		} else if (age >= 21 && age <= 54) {
			if (parkType == 1) {
				price = 25;
			} else if (parkType == 2) {
				price = 30;
			} else {
				price = 45;
			}
		} else if (age >= 13 && age <= 20) {
			if (parkType == 1) {
				price = 20;
			} else if (parkType == 2) {
				price = 25;
			} else {
				price = 40;
			}
		} else if (age >= 3 && age <= 12) {
			if (parkType == 1) {
				price = 10;
			} else if (parkType == 2) {
				price = 15;
			} else {
				price = 20;
			}
		} else {
			if (parkType == 1) {
				price = 0;
			} else if (parkType == 2) {
				price = 7;
			} else {
				price = 5;
			}
		}
		
		parkName = parkType == 1 ? "Theme Park" : parkType == 2 ? "Water Park " : "Both Park";
		
		System.out.println("Ticket price for option "+ parkName + "and for age " + age);
		System.out.println("RM"+price);

	}
}
