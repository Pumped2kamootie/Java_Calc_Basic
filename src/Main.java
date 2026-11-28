import java.util.Scanner;

public class Main {

     public static void main(String[] args)  {

         //Programs starts here.
       //The following code prints basic information about the program.

       System.out.println("Java Calculator");
       System.out.println("Created by: Pumped2kamootie");
       System.out.println("Version: 1.0");
       System.out.println();
       System.out.println();

       //Print 1st request to user

       System.out.println("Please enter your first number into the terminal.");


         //create scanner object for user input.
         Scanner userInput = new Scanner(System.in);

         //request user input for calculations

            int numberOne = userInput.nextInt();

            //Print the 2nd request to the user.

                System.out.println("Please enter your second number into the terminal.");
            int numberTwo = userInput.nextInt();
            int sum = numberOne + numberTwo;

         //Print 1st and 2nd number as well as the sum of the two numbers.

             System.out.println("1st Number: " + numberOne);
             System.out.println("2nd Number: " + numberTwo);
             System.out.println("Sum of the two numbers: " + sum);

             //close the scanner object
                userInput.close();
    }
}
