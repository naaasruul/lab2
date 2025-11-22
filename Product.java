// NASRULHAQ HIDAYAT BIN ABDUL LATIFF
// BC253219

package lab2_test;
import java.util.Scanner;

public class Product {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter product name 1: ");
            String productName_1 = input.next();

            System.out.print("Enter price 1: ");
            double productPrice_1 = input.nextDouble();

            System.out.print("Enter product name 2: ");
            String productName_2 = input.next();

            System.out.print("Enter price 2: ");
            double productPrice_2 = input.nextDouble();

            System.out.print("Enter product name 3: ");
            String productName_3 = input.next();

            System.out.print("Enter price 3: ");
            double productPrice_3 = input.nextDouble();

            System.out.println("-------------------------------------------");
            System.out.printf("%10s | %10.2f\n", productName_1, productPrice_1);
            System.out.printf("%10s | %10.2f\n", productName_2, productPrice_2);
            System.out.printf("%10s | %10.2f\n", productName_3, productPrice_3);
            System.out.println("-------------------------------------------");
            input.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
