/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;
import java.util.Random;
class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 2 numbers to create a range for your random number");
		System.out.print("Please enter an integer: ");
		
		Integer first = sc.nextInt();
		
		System.out.print("Please enter a second integer (bigger than the first one): ");
		
		Integer second = sc.nextInt();
		System.out.println();
		
		System.out.println("Your range is between "+first+" and "+second);
		System.out.println("Here are 5 numbers generated in that range");
		
		System.out.print((int)(Math.random()*(second)));
		System.out.print(", " + (int)(Math.random()*(second - first) + first));
		System.out.print(", " + (int)(Math.random()*(second - first) + first));
		System.out.print(", " + (int)(Math.random()*(second - first) + first));
		System.out.print(", " + (int)(Math.random()*(second - first) + first));
		
		
		
	}
}
