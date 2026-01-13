/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Welcome to the Casino!"); 
		System.out.println("Would you like to play slots?"); 
		System.out.println("");
		
		String yn = sc.nextLine();
		System.out.println("");
		
		if(yn.equals("no") || yn.equals("n") || yn.equals("No") || yn.equals("N")){
			
			System.out.println("Ok, come back soon!");
			
			}
		
		if(yn.equals("y") || yn.equals("yes") || yn.equals("Yes") || yn.equals("Y")){
			
			System.out.println("  You will start out with 100 dollars");
			System.out.println("   If you match 2 numbers, you double your money");
			System.out.println("   If you match 3 numbers, you triple your money");
			System.out.println("   If you match 0 numbers, you dont win anything");
			System.out.println();
			System.out.println("------------------------------------------");
			
			int money = 100;
			
		while(true){
			if(money <= 0){
				
				System.out.println();
				System.out.println("-------------------------------------");
				System.out.println();
				
				System.out.println("You have ran out of money :(");
				System.out.println("Better luck next time");
				
				break;
				
			}
			
			int a = ((int)(Math.random()*(10 - 1) + 1));
			int b = ((int)(Math.random()*(10 - 1) + 1));
			int c = ((int)(Math.random()*(10 - 1) + 1));
				
				
				System.out.println("You have " + money + " dollars to spend");
				System.out.println("How much would you like to bet?");
				System.out.println();
				
				int msp = sc.nextInt();
				
			if(msp > money){
				
				System.out.println("Please input a smaller amount");
				System.out.println();
				
			}
			
			else if(msp <= money){
				System.out.println("Great! Your Rolls are:");
				
				System.out.println("| " + a + " || " + b + " || " + c + " |");
			
			if(a != b && a != c && b != c){
				System.out.println("You didn't win anything this time ");
				System.out.println();
				
				money = money - msp;
					
				System.out.println("Do you want to keep playing slots?");
				
				sc.nextLine();
				System.out.println();
				
				String aba = sc.nextLine();
			
			if(aba.equals("y") || aba.equals("yes") || aba.equals("Yes") || aba.equals("Y")){
				
			}
				
			if(aba.equals("no") || aba.equals("n") || aba.equals("No") || aba.equals("N")){
				
				System.out.println("Ok, come back soon!");
				
				break;
				
			}
				
				System.out.println();
				System.out.println("--------------------------------------");
				System.out.println();
				
		}
			
			if(a == b || a == c || b == c ){
				
				if(a == b && b == c){
				System.out.println("You won big! You've tripled your bet");
			
				money = money - msp;
				msp = msp * 3;
				money = money + msp;
			
				System.out.println("Do you want to keep playing slots?");
				
				sc.nextLine();
				System.out.println();
				
				String ino = sc.nextLine();
			
			if(ino.equals("y") || ino.equals("yes") || ino.equals("Yes") || ino.equals("Y")){
				
				}
				
			if(ino.equals("no") || ino.equals("n") || ino.equals("No") || ino.equals("N")){
				
				System.out.println("Ok, come back soon!");
				
				break;
				
				}
		
				System.out.println();
				System.out.println("--------------------------------------");
				System.out.println();
					
			}
			
				else{
					
				System.out.println("You won! your bet has now doubled");
				System.out.println();
				
				money = money - msp;
				msp = msp * 2;
				money = money + msp;
				
				System.out.println("Do you want to keep playing slots?");
				
				sc.nextLine();
				System.out.println();
				
				String ino = sc.nextLine();
			
			if(ino.equals("y") || ino.equals("yes") || ino.equals("Yes") || ino.equals("Y")){
				
				}
			
			if(ino.equals("no") || ino.equals("n") || ino.equals("No") || ino.equals("N")){
				
				System.out.println("Ok, come back soon!");
				
				break;
				
				}
			
				System.out.println();
				System.out.println("--------------------------------------");
				System.out.println();
				
	
				}
			}
		}
			
	}
	
		}
	}
}