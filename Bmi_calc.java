package lab2_test;
import java.util.Scanner;
public class Bmi_calc {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String bmi_result;
		boolean disease = true;
		System.out.println("""
				BMI information:
				BMI (18.5-24.9)  Normal
				BMI (25-29.9)  Over Weight
				BMI (30-34.9)  Obese
				BMI (>=35)  Severely Obese
				********************************************
									""");
		System.out.println("Enter Gender: ");
		System.out.println("""
				********************************************
				1. Man
				2. Women
				********************************************
									""");
		int gender = scanner.nextInt();
		
		System.out.println("Enter Height: ");
		double height = scanner.nextDouble();
		
		System.out.println("Enter Weight: ");
		double weight = scanner.nextDouble();
		
		System.out.println("Enter Waist: ");
		double waist= scanner.nextDouble();
		
		
		double bmi = weight / (height*height);
		
		if(bmi >= 18.5 && bmi <= 24.9) {
			bmi_result = "Normal";
		} else if(bmi >= 25 && bmi <= 29.9) {
			bmi_result = "Overweight";
		} else if(bmi >= 30 && bmi <= 34.9) {
			bmi_result = "Obese";
		} else {
			bmi_result = "Severely Obese";
		}
		
		if(gender == 1) {
			if(waist < 40) {
				disease = true;
			}else {
				disease = false;
			}
		}else if( gender == 2) {
			if(waist < 35) {
				disease = true;
			}else {
				disease =false;
			}
		}else {
			System.out.println("Wrong option");
		}
		
		String genderName = gender == 1 ? "Man":"Women";
		System.out.println("Gender: " + genderName);
		System.out.println("Waist: " + waist);
		System.out.println("BMI Result: " + bmi_result);
		
		if(disease) {
			System.out.println("CAUTION!!!");
			System.out.println("----- HIGHER RISK FOR HEART DISEASE AND TYPE 2 DIABETES!!------");
		}else {
			System.out.println("----- LOWER RISK FOR HEART DISEASE AND TYPE 2 DIABETES!!------");
		}
		
		
		
	}
	
	
}
