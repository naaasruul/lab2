	package lab2_test;
	import java.util.Scanner;
	
	public class Word {
		public static void main(String[] Args) {
			
			Scanner input = new Scanner(System.in);
			String result = "";
			
			System.out.println("Enter 2 word: ");
			String user_input = input.nextLine().trim();
			
			int first_index = user_input.indexOf(" ");
			int last_index = user_input.lastIndexOf(" ");
			
			if(first_index != -1) {
				String word_1 = user_input.substring(0, first_index);
				String word_2 = user_input.substring(last_index+1);
				
				System.out.println("1) "+ word_1);
				System.out.println("2) "+ word_2);
				
				String longest_word = ( word_1 .length() > word_2.length() ) ? word_1 : ( word_1 .length() < word_2.length() ) ? word_2: "Equal";
				
				System.out.println("Longest Word: " + longest_word);
				
			}else {
				System.out.println("you have to insert 2 separated by space");
			}
			
		}
	}
