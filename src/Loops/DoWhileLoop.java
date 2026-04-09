package Loops;

import java.util.Scanner;


public class DoWhileLoop {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double total =0;
		char choice ;
		
		do {
			System.out.println(" Enter Total Price =");
			double price = sc.nextDouble();
			total +=price;
			
			System.out.println("Add more Item ? (a/n) =");
			
			choice = sc.next().charAt(0);
		
			
		
		System.out.println("Total Bill: " + total);
		
		} while (choice == 'y' || choice == 'Y');
		System.out.println("Total Bill: " + total);

        sc.close();
    }
}
       
