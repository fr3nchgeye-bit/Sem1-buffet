/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.println("Im thinking of a number between 1 and 1000"); 
		System.out.println("What is it?");
		
		Integer A = (int)(Math.random()*(1000-1)+1);
		Integer B = sc.nextInt();
		
		
	System.out.println(A);
		
		if(A > B){
		
		} 
		
		else if(true) {
			System.out.println("Your number is higher");
		}
	    if(A < B){
	    	
	    }
	    
	   	else if(true) {
			System.out.println("Your number is lower");
		}
		
	
	}
}
