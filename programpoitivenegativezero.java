package java_1;

import java.util.Scanner;

public class programpoitivenegativezero {

	public static void main(String[] args) {
		  Scanner si = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = si.nextInt();

	        if (num > 0) {
	            System.out.println(" Positive number");
	        } 
	        else if (num < 0) {
	            System.out.println("Negative number");
	        }
	        else if (num == 0) {
	            System.out.println("  Zero ");
	        }
		
	}

}
