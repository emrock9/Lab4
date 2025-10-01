import java.util.Scanner;
/**
 * This program will convert farenheit to celsius and vice versa based on user input.
 * 1) Set vars for inputs and outputs
 * 2) Prompt user to enter a number along with C or F
 * 3) Create do-while loop containing rule to exit/block entry from/into loop
 * 4) Prompt user to input valid unit
 * 5) Convert inputTemp based on inputUnit with if-else statement
 * 6) Prompt user if they would like to convert again using while loop
 *
 * @author Mark Lorenz
 * @version v1.0
 * @since 9/28/2025
 */
public class TemperatureProblem{ 
    public static void main (String[] args){
        ////vars section
        int inputTemp, repeat;
        double output;
        char inputUnit;//create vars for inputTemp, output (num with decimal), and char inputUnit
        Scanner keyboard = new Scanner(System.in);//create Scanner object to read in keyboard

        do{ ////create working program and then put in do-while
            System.out.print("Please enter a whole number: ");
            inputTemp = keyboard.nextInt();

            do {
                System.out.print("Please enter F or C (celsius or farenheit): ");
                inputUnit = Character.toUpperCase(keyboard.next().charAt(0));

                if (inputUnit != 'F' && inputUnit != 'C') {
                    System.out.println("Invalid unit. Please enter F or C: ");
                }
            } while (inputUnit != 'C' && inputUnit != 'F');
            //convert F to C
            if (inputUnit == 'f' || inputUnit == 'F') {
                output = (inputTemp - 32) * 5.0 / 9.0;
                System.out.printf("%d F = %.1f C%n", inputTemp, output);
            } else { //Convert C to F            
                output = (inputTemp * 9.0 / 5.0) + 32;
                System.out.printf("%d C = %.1f F%n", inputTemp, output); }

            System.out.print("Would you like to convert another temperature (Y/N)?: ");
            repeat = Character.toUpperCase(keyboard.next().charAt(0));

        } while (repeat == 'Y' || repeat == 'y');
    }//// end main ()
}//// end class
