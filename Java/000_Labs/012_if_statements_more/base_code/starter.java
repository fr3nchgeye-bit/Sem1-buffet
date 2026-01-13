/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.print("First Integer: "); 
		Integer A = sc.nextInt();
		
		System.out.print("Second Integer: ");
		Integer B = sc.nextInt();
		
		System.out.println();
		
		if(A == B){
			System.out.print("These 2 numbers are the same!");
		}
		
		if(A!=B){
			System.out.print("These 2 numbers are different!");
		}
		
		
		
		

	}
}
