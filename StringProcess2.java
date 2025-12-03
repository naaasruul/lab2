package lab2_test;
import java.util.Scanner;
//NASRULHAQ HIDAYAT BIN ABDUL LATIFF
//BC253219
//CCS3100
//LAB 5
public class StringProcess2 {
	 public static void main(String[] args) {
	        
	        Scanner input = new Scanner(System.in);

	        System.out.print("Enter first string: ");
	        String first = input.nextLine();

	        if (first.length() > 8) {
	            System.out.println("Valid password");
	        } else {
	            System.out.println("Invalid password");
	        }

	        System.out.println();

	        System.out.print("Enter second string: ");
	        String second = input.nextLine();

	        String secondUpper = second.toUpperCase();

	        String combined = secondUpper + " " + first;

	        System.out.println();
	        System.out.println("New string : " + combined);

	        input.close();
	    }
}
