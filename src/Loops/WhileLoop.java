package Loops;

import java.util.Scanner;

public class WhileLoop {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
	  double total = 0;
	  
	  char choice = 'y';
	  
	  while ( choice == 'y' || choice == 'Y') {
		  
		  System.out.println("Enter item Price =");
		  
		  double price = sc.nextDouble();
		  
		  
		  total += price;
		  
		  System.out.print("Add more items? (y/n) = ");
		 
		  choice = sc.next().charAt(0); 
		  
		  
	  }
	  
	  System.out.println("Total Bill  = " + total);
	  sc.close();
	  
	  
		
		
		
		
	}

}
