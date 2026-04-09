package Loops;

import java.util.Scanner;

public class ForLoop {

	public static void main(String[] args) {
		
   Scanner sc = new Scanner(System.in);
		
   System.out.println("Enter number of items = ");
   int n = sc.nextInt();
   
	double total = 0;
	
	for (int i = 1; i <= n;   i++) {
		System.out.println(" Enter Price of item " + i + "=");
		double price = sc.nextDouble();
		 total += price;
		 	 
	}
	System.out.println("Total Bill =" + total);
	sc.close();
	
	
		
	
		
		
		
	}

}
