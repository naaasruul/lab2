package lab2_test;
import java.util.Scanner;
public class DecimalConverter {
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a hex digit (0-9 or A-F): ");
        String hex = input.next().toUpperCase();  

        char c = hex.charAt(0);

        if (c >= '0' && c <= '9') {
            System.out.println("Decimal value: " + (c - '0'));
        } else if (c >= 'A' && c <= 'F') {
            System.out.println("Decimal value: " + (c - 'A' + 10));
        } else {
            System.out.println("Invalid hexadecimal digit!");
        }
    }
}
