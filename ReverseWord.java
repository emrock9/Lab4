import java.util.Scanner;
/**
 * This program will move the first letter of a given word to the end of it and determine if it returns
 * the original word still.
 * 1) Create do-while loop to start program
 * 2) Use the while in do-while to manipulate input
 * 3) use if-else to determine if the recombined word is a palindrome
 * 4) Prompt user to process another set of words using yes/no
 *
 * @author Mark Lorenz
 * @version v1.0
 * @since 9/28/2025
 */
public class ReverseWord{ 
    public static void main (String[] args){
        ////vars section
        String word, remaining, combined, flipped;//String for word, remaining, combined, and flipped
        char firstLetter;//char for firstLetter

        Scanner keyboard = new Scanner(System.in);//Create Scanner object to get input

        do { ////optional do while. Get main program up and running and then the
            System.out.println("Please enter a set of words separated by spaces, with the last word being quit: ");
            word = keyboard.next().toLowerCase();
            while (!word.equals("quit")){
                firstLetter = word.charAt(0);
                remaining = word.substring(1);
                combined = remaining + firstLetter;
                flipped = "";

                for (int i = combined.length()-1;i>=0;i--) {
                    flipped += combined.charAt(i);
                }

                if (word.equals(flipped))
                    System.out.println(word + " works!");
                else 
                    System.out.println(word + " does not work!");

                word = keyboard.next().toLowerCase(); //Gets next word
            }

            System.out.print("Do you want to process a new list of words? Enter yes to continue, or no to end process: ");

        } while (keyboard.next().equalsIgnoreCase("yes"));
    } ////end main ()
} ////end class