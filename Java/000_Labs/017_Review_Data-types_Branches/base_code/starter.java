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

		
		System.out.println("What is your name?");
		String name = sc.nextLine();
		
		System.out.println("What be your title?");
		String title = sc.nextLine();
		
		System.out.println();
		System.out.println("where are you from?");
		String place = sc.nextLine();
		
		System.out.println();
		System.out.print("What should thoust class be?");
		System.out.println(" Wizard, Rouge, or a Viking?");
		String clas = sc.nextLine();
		System.out.println();
		
		if(clas.equals("Wizard")){
			System.out.println("Wizard? Good choice");
		}
		else if(clas.equals("Viking")){
			System.out.println("A Viking? Excellent pick");
		}
		else if(clas.equals("Rouge")){
			System.out.println("A Rouge? Rather intriguing");
		}
		
		
		System.out.println();
		System.out.println("You have 20 skill points to spend, choose wisely");
		
		System.out.println();
		System.out.println("How many points would you like to put into strength?: ");
		Integer strength = sc.nextInt();
		
		Integer one = (20 - strength);
		
		System.out.println();
		System.out.println("You have " + one + " points left");
		System.out.println();
		
		System.out.println("How many points would you like to put into Intelligence?: ");
		Integer intelegence = sc.nextInt();
		
		int two = (one - intelegence);
		
		System.out.println();
		System.out.println("You have " + two + " points left");
		System.out.println();
		
		System.out.println("How many points would you like to put into Dexterity?: ");
		Integer dexterity = sc.nextInt();
		
		int three = (two - dexterity);
		
		System.out.println();
		System.out.println("You have "+three+" points left");
		System.out.println();
		
		System.out.println("How many points would you like to put into Charisma?:");
		int charisma = sc.nextInt();
		
		int four = (three - charisma);
		
		if(four == 0){
			System.out.println();
			System.out.println("You have zero points left");
			System.out.println();
			System.out.println("----------------------------------------");
			System.out.println();
			System.out.println("God speed " + name +", " + title + " of " + place);
			System.out.println("You are a " + clas + " with the following stats:");
			System.out.println("Strength - " +strength);
			System.out.println("Intelligence - " + intelegence);
			System.out.println("Dexterity - " + dexterity);
			System.out.println("Charisma - 0");
			}
		else if(four >= 0){
			System.out.println();
			System.out.println("You have" + four + "points left over");
			System.out.println();
			System.out.println("----------------------------------------");
			System.out.println();
			System.out.println("God speed" + name +", " + title + " of " + place);
			System.out.println("You are a " + clas + " with the following stats:");
			System.out.println("Strength - " +strength);
			System.out.println("Intelligence - " + intelegence);
			System.out.println("Dexterity - " + dexterity);
			System.out.println("Charisma - 0");
			}		
		}
	}

