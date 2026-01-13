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
	int B;
	B = ((int)(Math.random()*100));
	int A;
	A = ((int)(Math.random()*100));

	boolean notsame;
	notsame = (B!=A);
	boolean same;
	same = (B==A);
	
	System.out.println("In front of you are 2 numbers, are they the same?");
	System.out.println();
	System.out.println(A + " and " + B);
	
	String b = sc.nextLine();
		
		if(notsame && b.equals("no")){
			System.out.println("You have chosen wisely");
		}
		if(same && b.equals("no")){
			System.out.println("You have chosen poorly");
		}
		if(notsame && b.equals("yes")){
			System.out.println("You have chosen poorly");
		}
		if(same && b.equals("yes")){
			System.out.println("You have chosen wisely");
		}
		
		
	}
}
