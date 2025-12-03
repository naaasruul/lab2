package lab2_test;
import java.util.Scanner;
//NASRULHAQ HIDAYAT BIN ABDUL LATIFF
//BC253219
//CCS3100
//LAB 5
public class StringProcess {
	public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first String : ");
        String first = input.nextLine();

   
        if (first.length() > 10) {
            String sub = first.substring(4, 10);
            System.out.println("Substring from 5 to 10 : " + sub);
            
            System.out.println();

            System.out.print("Enter second String : ");
            String second = input.nextLine();


            if (first.contains(second)) {
                System.out.println("Second String exists in First String");
                System.out.println();
          
                String newFirst = first.replace(second, "-replaced-");
                System.out.println("New first String : " + newFirst);

            } else {
                System.out.println("Second string does not exist in first string");
            }
        } else {
            System.out.println("String length less than 10");
        }

        

        input.close();
    }
}
