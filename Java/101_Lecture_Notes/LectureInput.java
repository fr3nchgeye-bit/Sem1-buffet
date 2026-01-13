/*
    Lecture note example - Input!!
*/

import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        
        System.out.println("☕Hola Amigos! Welcome to Frijoles Relámpago !!!☕");
        System.out.println("Here is the menu");
        System.out.println();
        System.out.println("1) ☕ Cinnamon Esspresso  5.99");    
        System.out.println("2) 🍵 Electric Horchata   7.99");
        System.out.println("3) 🍵 Spiced Jamaica      4.00");
        System.out.println();
        
        
        System.out.println("Who's order is this?");
        String name = sc.nextLine();
        System.out.println();
        System.out.println("How many shots of Cinnamon Esspresso do you want?");
        Integer esp = sc.nextInt();
        System.out.println();
        System.out.println("Alrighty, how much Caffinated Horchata do you wnat?");
        Integer cha = sc.nextInt();
        System.out.println();
        System.out.println("And how many Jamaica do you want");
        Integer jam = sc.nextInt();
        System.out.println();
        
        double price1 = esp * 5.99;
        double price2 = cha * 7.99;
        double price3 = jam * 4.00;
        
        System.out.println("How much would you like to tip?");
        double tip = sc.nextDouble();
        System.out.println();
        
        double total = price1 + price2 + price3 + tip;
        
        System.out.println("-----------------------------");    
        System.out.println(name +"'s Receipt");
        System.out.println(esp + " X Cinnamon Esspresso = $" + price1);    
        System.out.println(cha + " X Electric Horchata = $" + price2);    
        System.out.println(jam + " X Spiced Jamaica = $" + price3);
        System.out.println("-----------------------------");
        System.out.println("The Grand Total is - " + total);    
        
	}
}
