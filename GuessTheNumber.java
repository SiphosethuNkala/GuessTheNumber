/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package guessthenumber;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class GuessTheNumber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
           Scanner scanner = new Scanner(System.in);
        
        int secretNumber = 7;  // fixed number
        int guess;
        int attempts = 0;
        
        System.out.println("Welcome to the Guessing Number Game!");
        System.out.println("I'm thinking of a number between 1 and 10.");
        
        // do-while loop ensures at least one attempt
        do {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;
            
            if (guess != secretNumber) {
                System.out.println("Try again!");
            }
            
        } while (guess != secretNumber);
        
        System.out.println("Congratulations! You guessed it in " + attempts + " attempts!");
        
        scanner.close();
    }
}


      
      

    
    

