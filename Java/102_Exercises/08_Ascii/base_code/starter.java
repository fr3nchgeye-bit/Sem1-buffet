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
		System.out.println("Enter one of three words: "); 
		
		System.out.println("Bird");
		System.out.println("Rocket");
		System.out.println("Nerd");
		
		String A = sc.nextLine();
		
		System.out.println();
		
		if(A.equals("Bird")){
			System.out.println("       ___");
			System.out.println("      /   \\");
			System.out.println("     <  *  \\     ////");
			System.out.println("      \\    \\__/////");
			System.out.println("       \\         /");
			System.out.println("        \\_______/");
			System.out.println("          |    |");
			System.out.println("         /|\\ /|\\");
		}
		else if(A.equals("Rocket")){
			System.out.println("           __");
			System.out.println("          /  \\");
			System.out.println("         /    \\");
			System.out.println("        /  __  \\");
			System.out.println("       |  /  \\  |");
			System.out.println("       |  \\__/  |");
			System.out.println("       | ______ |");
			System.out.println("      / / /|||\\ \\ \\");
			System.out.println("     |_/  //|\\\\  \\_|");
		}
		else if(A.equals("Nerd")){
			System.out.println("                _______");
			System.out.println("               /       \\");
			System.out.println("              / /     \\ \\");
			System.out.println("             /-|0|---|0|-\\");
			System.out.println("            /   _______   \\");
			System.out.println("           |   /|_____|\\   |");
			System.out.println("           | * \\_______/ * |");
			System.out.println("            \\ *        * */");
			System.out.println("             \\           /");
			System.out.println("              \\_________/ ");
		}
		else{
			System.out.print("Invalid input");
		}
	}
}
