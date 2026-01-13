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
		System.out.print("First number: "); 
		Integer A = sc.nextInt();
		
		System.out.println(""); 
		System.out.print("Second number: "); 
		Integer B = sc.nextInt();
		
		System.out.println(""); 
		System.out.print("Third number: "); 
		Integer C = sc.nextInt();
		
		System.out.println(""); 
		
		if((B>A) && (B>C)){
			System.out.print("The biggest number is the second one, " + B);
		}
		
		if((A>B) && (A>C)){
			System.out.print("The biggest number is the first one, " + A); 
		}
		
		if((C>A) &&(C>B)){
			System.out.print("The biggest number is the last one, " + C); 
		}
		
		System.out.println();
		
		if((A<C) && (A<B)){
			System.out.print("The lowest number is the first one, " + A);
		}
		
		if((B<A) && (B<C)){
			System.out.print("The lowest number is the second one, " + B);
		}
		
		if((C<A) && (C<B)){
			System.out.print("The lowest number is the last one, " + C);
		}
		
		System.out.println();
		
		
		
		
	}
}
