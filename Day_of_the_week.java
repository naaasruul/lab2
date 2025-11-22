// Iyaad Dzulkarnaen Bin Salleh
// BC 250856
// LAB 6

// package week_6_assignment;

import java.util.Scanner;
public class Day_of_the_week {
public static void main (String[] args) {
	
	Scanner scanner = new Scanner(System.in);
	
	System.out.print("Enter year: e.g., 2012: ");
	int year = scanner.nextInt();
	
	System.out.print("Enter month: 1-12: ");
	int m = scanner.nextInt();
	
	System.out.print("Enter the day of the month: 1-31: ");
	int q = scanner.nextInt();
	
	double j = year / 100, k = year % 100, h = 0, newyear = 0;
	
	m = m == 1 ? 13 : m == 2 ? 14 : m;
	
	if (m >= 3 && m<=12) {
		h = (q + ((26*(m+1))/10) + k + (k/4) + (j/4) + (5*j)) % 7;
	} else if (m>=1 && m<=2) {
		year = year - 1;
		h = (q + ((26*(m+1))/10) + k + (k/4) + (j/4) + (5*j)) % 7;
	}
	
	
	if (h==0) {
		System.out.println("Day of the week is Saturday");
	} else if (h== 1) {
		System.out.println("Day of the week is Sunday");
	} else if (h== 2) {
		System.out.println("Day of the week is Monday");
	} else if (h== 3) {
		System.out.println("Day of the week is Tuesday");
	} else if (h== 4) {
		System.out.println("Day of the week is Wednesday");
	} else if (h== 5) {
		System.out.println("Day of the week is Thursday");
	} 
	
	}
}
