package lab2_test;

import java.util.Scanner;
//NASRULHAQ HIDAYAT BIN ABDUL LATIFF
//BC253219
//CCS3100
//LAB 6
public class VisitorFee {
	public static void main(String[] Args) {
		Scanner input = new Scanner(System.in);

		System.out.println("ZOO NEGARA ENTRANCE TICKET PAYMENT SYSTEM");
		System.out.println("");

		double total_payment = 0;

		boolean buy_again = true;
		boolean is_visit = false;
		String more_ticket = "N";

		while (buy_again || is_visit) {
			System.out.println("******VISITOR*******");

			System.out.println("Enter Nationality: ");
			String nationality = input.next();

			if (nationality.equals("M")) {
				System.out.println("Choose category of visitor: ");
				System.out.println("A - Adult");
				System.out.println("C - Children");
				System.out.println("S - Senior");

				String category_visitor = input.next();

				double adult_price = 43.0;
				double children_price = 16.0;
				double senior_price = 21.0;

				double total_amount = 0;

				System.out.println("Number of tickets: ");
				int ticket_amount = input.nextInt();

				if (category_visitor.equals("A")) {
					total_amount = adult_price * ticket_amount;
				} else if (category_visitor.equals("C")) {
					total_amount = children_price * ticket_amount;
				} else if (category_visitor.equals("S")) {
					total_amount = senior_price * ticket_amount;
				} else {
					System.out.println("Not an option!");
				}

				System.out.println("Total is RM" + total_amount);

				System.out.println("Buy more ticket? (Y/N)");
				more_ticket = input.next();

				total_payment = total_payment + total_amount;

				buy_again = more_ticket.equals("N") ? false : true;

			} else if (nationality.equals("F")) {
//				System.out.println("Foreigner");
				System.out.println("Enter Classification: ");
				System.out.println("I - Kad / Working Permit / Dependent Pass");
				System.out.println("E - Asean");
				System.out.println("O - Others");

				String classification = input.next();

				System.out.println("Choose category of visitor: ");
				System.out.println("A - Adult");
				System.out.println("C - Children");
				System.out.println("S - Senior");

				String category_visitor = input.next();

				double adult_price = classification.equals("I") ? 50.0 : classification.equals("E") ? 61.00 : 82.0;

				double children_price = classification.equals("I") ? 25.0 : classification.equals("E") ? 33.00 : 43.0;

				double senior_price = classification.equals("I") ? 50.0 : classification.equals("E") ? 61.00 : 82.0;

				double total_amount = 0;

				System.out.println("Number of tickets: ");
				int ticket_amount = input.nextInt();

				if (category_visitor.equals("A")) {
					total_amount = adult_price * ticket_amount;
				} else if (category_visitor.equals("C")) {
					total_amount = children_price * ticket_amount;
				} else if (category_visitor.equals("S")) {
					total_amount = senior_price * ticket_amount;
				} else {
					System.out.println("Not an option!");
				}

				System.out.println("Total is RM" + total_amount);

				System.out.println("Buy more ticket? (Y/N)");
				more_ticket = input.next();

				total_payment = total_payment + total_amount;

				buy_again = more_ticket.equals("N") ? false : true;

			} else {
				System.out.println("Not an option!");
			}

			if (more_ticket.equals("N")) {
				System.out.println("The total payment for receipt is RM" + total_payment);

				System.out.println("Process another  visitor (Y/N)?: ");

				String visit = input.next();
				is_visit = visit.equals("N") ? false : true;

				total_payment = is_visit ? 0 : total_payment;
			}

		}
		
		System.out.println("Application Finish.");

	}
}
