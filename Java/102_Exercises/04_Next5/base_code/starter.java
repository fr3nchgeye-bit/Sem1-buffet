/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
System.out.print("Please enter any number: ");
Integer A = sc.nextInt();
System.out.println();
System.out.println("Here are the next 5 numbers!");

System.out.print(0 + A +", ");
System.out.print(1 + A +", ");
System.out.print(2 + A +", ");
System.out.print(3 + A +", ");
System.out.println(4 + A);

System.out.println();
System.out.println("Here are the first 5 multiples of "+A+"!");

System.out.print(1*A+", ");
System.out.print(2*A+", ");
System.out.print(3*A+", ");
System.out.print(4*A+", ");
System.out.println(5*A);

System.out.println();
System.out.println("Here is "+A+" divided by 100!");

double B = 100;
System.out.println(A/B);

System.out.println();
System.out.println("And here is "+A+" divided by 10");

double C = 10;
System.out.println(A/C);



	}
}
