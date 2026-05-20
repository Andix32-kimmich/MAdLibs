import java.util.Scanner;
public class MadLibs
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("~~~Welcome to MadLibs!~~~\n");
        System.out.print("Enter a plural noun: ");
        // declare a variable for the entered plural noun & assign the entered value to it
     String pluralNoun = input.nextLine();
        System.out.print("\nEnter a color:");
      String color1 = input.nextLine();
        System.out.print("\nEnter another color: ");
       String color2 = input.nextLine();
        System.out.print("\nEnter a food:");
      String food = input.nextLine();
        System.out.print("\nEnter another plural noun: ");
      String pluralNoun2 = input.nextLine();

        System.out.println("\n~~~Your completed MadLibs~~~\n");
        // complete the MadLibs by inserting your variables into the print statements and view your final product!
        // un-comment the print statements below
        System.out.println("Roses are " + pluralNoun);
         System.out.println( color1 + " are " + color2);
          System.out.println("I like " + food );
          System.out.println("Do " + pluralNoun2 + " like them too?");
    
        
    }
}