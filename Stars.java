import java.util.Scanner;
/**
 * This program will generate a diamond based on the width input by the user.
 * 1) Prompt user for max width
 * 2) Create if statement to ensure width is always an odd number
 * 3) Nested for loops to generate spaces and stars as necessary
 * 4) Print statements to generate stars and spaces, and to get to next line
 * 
 *
 * @author Mark Lorenz
 * @version v1.0
 * @since 9/30/2025
 */
public class Stars {
    public static void main (String args[]){
        ////vars section
        int width, line, spaces, stars;//int for width (largest width of stars), line, spaces, and stars
        Scanner keyboard = new Scanner(System.in);//Scanner to get user input, something like "Enter max width for stars"
        System.out.print("Enter the max width for the diamond: ");
        width = keyboard.nextInt();
        if (width%2==0) {
            width++;//test to see if width is even (width%2==0). If true increment width by 1.
        }
        ////top half section
        for (line = 1, spaces = width / 2 ;line <= width / 2 + 1; line++, spaces--) { ////how many lines should be
            ////based on width
            for (int i = 1; i<= spaces; i++){ //this is for spaces
                System.out.print(" ");
            }
            for (stars=  1; stars <= line * 2 - 1; stars++){ //this is for stars
                System.out.print("*");
            }
            System.out.println(""); //this gets to next line
        }

        ////bottom half
        for (line = width/2, spaces = 1; line > 0; line--, spaces++){ 
            for (int i = 1; i <= spaces;i++){ //this is for spaces
                System.out.print(" ");
            }
            for (stars = 1; stars <= line * 2 - 1; stars++){ //this is for stars
                System.out.print("*");
            }
            System.out.println(""); //this gets to next line
        }
    } ////end main()
} ////end class
