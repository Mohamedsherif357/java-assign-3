package java_1;

import java.util.Scanner;

public class salaryupdate {

	public static void main(String[] args) {
		Scanner update =new Scanner(System.in);
		System.out.println("enter you salary:");
		
		int salary =update.nextInt();
		
		salary +=5000;
		System.out.println("increment to add:"+salary);
		
		salary -=6778;
		System.out.println("increment to subration:"+salary);
		
		salary *=5;
		System.out.println("increment to mutiplication:"+salary);
		
		salary /=2;
		System.out.println("increment to division:"+salary);
		
	}

}
