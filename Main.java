import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {

        Scanner in = new Scanner(System.in);
        int davesWholeNumber = 0;
        double davesDecimalNumber;
        String davesWord;
        String trash = "";

        System.out.print("Enter a whole number: ");
        if (in.hasNextInt())
        {
            // Okay to read as an integer
            davesWholeNumber = in.nextInt();
            in.nextLine();
        }
        else
        {
            // User has not typed an integer
            trash = in.nextLine();
            System.out.println("\nYou said your whole number was: " + trash);
            System.out.println("Run the program again and enter a valid whole number!");
            System.exit(0);
        }

        System.out.print("Enter a number with a decimal: ");
        davesDecimalNumber = in.nextDouble();

        System.out.print("Enter a word: ");
        davesWord = in.next();

        System.out.println(); // prints a blank line

        System.out.println("The whole number entered was " + davesWholeNumber + ".");
        System.out.println("The number with a decimal entered was " + davesDecimalNumber + ".");
        System.out.println("The word entered is " + davesWord + ".");
    }
}
