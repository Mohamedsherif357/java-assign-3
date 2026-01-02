package java_1;

import java.util.Scanner;

public class validateage {

	public static void main(String[] args) {
		Scanner num =new Scanner(System.in);
		System.out.println("enter your age:");
		int age=num.nextInt();
		if(age>=18 && age<=60) {
			System.out.println("valid age");
			
		}
		else {
			System.out.println("invalid age");
		}
	
	}

}
