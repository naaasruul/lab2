package lab2_test;

import java.util.Scanner;

public class Fee {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int 	fee;
		int credit_price;
		String programeName;
		
		System.out.println("Code Program: ");
		String code = scanner.next();

		System.out.println("Semester No: ");
		int semester = scanner.nextInt();

		System.out.println("Credit Hours Registered: ");
		int credit_hours = scanner.nextInt();
		System.out.println(code);
		if (code.equals("mcs")) {
			programeName = "Master of Computer Science";
			if (semester == 1) {
				fee = 1250;
			} else {
				fee = 1000;
			}
			credit_price = 250;
		} else if (code.equals("me")) {
			programeName = "Master of Environment";
			if (semester == 1) {
				fee = 1400;
			} else {
				fee = 1100;
			}
			credit_price = 250;
		} else if (code.equals("mpm")) {
			programeName = "Master of Plantation Management	";
			if (semester == 1) {
				fee = 1250;
			} else {
				fee = 1000;
			}
			credit_price = 275;
		} else if (code.equals("meoh")) {
			programeName = "Master of Environmental and Occupational Health";
			if (semester == 1) {
				fee = 1250;
			} else {
				fee = 1000;
			}
			credit_price = 350;
		}else {
			fee = 0;
			credit_price = 0;
			programeName = "";
		}
		
		int credit_hours_price = credit_price * credit_hours;
		int total_fee = fee + credit_hours_price;
		
		System.out.println("------------------------------------------------------------------------------------------");
		System.out.println("Master Program: " + programeName);
		System.out.println("Semester No: " + semester);
		System.out.println("Credit Hours: " + credit_hours);
		System.out.println("Total Tuition Fees: " + total_fee);
				
		

	}
}
