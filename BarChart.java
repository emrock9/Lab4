import java.util.Random;
/**
 * This program will generate three random numbers between 0 and 999, then place it into 
 * a bar chart with stars representing the hundreds place.
 * 1) Create Random generator
 * 2) Assign each of the three ints to generate between 0-999
 * 3) Print the numbers
 * 4) Create a bar chart for each number
 * 5) Use stars to indicate the 100s place
 * 6) If less than 100, print message
 * 7) Create new method to use printStars to simplify code
 *
 * @author Mark Lorenz
 * @version v1.0
 * @since 9/30/2025
 */
public class BarChart{
    public static void main (String[] args) {
        ////vars section
        int first, second, third;

        ////generate and assign random numbers section
        Random generator = new Random();
        first = generator.nextInt(1000);
        second = generator.nextInt(1000);
        third = generator.nextInt(1000);

        ////Print out numbers
        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);
        System.out.println(" ");

        ////Bar Chart Section
        System.out.println("NUMBER BAR CHART");

        ////Stars
        System.out.print("Number 1: ");
        printStars(first);
        System.out.print("Number 2: ");
        printStars(second);
        System.out.print("Number 3: ");
        printStars(third);
    }

    /**
     * Accept int input and prints stars
     * @param input - number of stars to print out
     */
    public static void printStars(int input){
        if (input < 100)
            System.out.print("<100, no stars");
        else {
            for (int i = 1; i <= input/100; i++)
                System.out.print("*");
        }
        System.out.println(" ");
    }
}
