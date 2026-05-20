import java.util.Scanner;
public class Tutorial 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        // How to assign console input to a variable:
         
        // print a message out to the console
        System.out.println("Example name: ");
        // Declare a variable - assign the value to the scanner object method.
        String name = input.nextLine(); // "input" is the object name .nextLine() is the method that grabs the next string from the console
        // print out name for example
        System.out.println("Your name is: " + name);
    }
}