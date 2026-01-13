/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
	System.out.print("Please enter an number: ");
	int num = sc.nextInt();
	
	
	int placer = 0;
	String potato = ("*");
	String star = ("*");
	
	System.out.println();
	

		while(placer < num){
	
		System.out.println(star);
		star = star + potato;
		placer = placer + 1;
		}
	

			}
		
	}

