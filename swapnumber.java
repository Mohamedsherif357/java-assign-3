package java_1;

import java.util.Scanner;

public class swapnumber {

	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		System.out.println("enter your frist number:");
		int a=scan.nextInt();
		System.out.println("enter your second number:");
		int b=scan.nextInt();
		
	
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After swaping:");
		
		System.out.println("a= "+a);
		System.out.println("b= "+b);
	}

}
