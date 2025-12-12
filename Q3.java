import java.util.Scanner;

/**
 * Write a description of class Q3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q3
{
    public static void main(String[] args)
    {
        String[] names={"Saroj","Sushant","Ujjwal", "Rabina", "Sandesh"};
         System.out.println("Initial Student List:");
        for (int i = 0; i < names.length; i++) 
        {
            System.out.println(names[i]);
        }
        System.out.println(names[2]);
        names[4] = "Bishal";   
        System.out.println(names[4]);
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a new name to update index (0–4): ");
        int index= scan.nextInt();
        scan.nextLine();
        System.out.print("Enter the new name: ");
        String newName = scan.nextLine();
        if (index>=0 && index<names.length)
        {
            names[index] = newName;
        } 
        else 
        {
            System.out.println("Invalid index as no update performed.");
        }
        System.out.println("Updated Names:");
        for (int i = 0; i < names.length; i++) 
        {
            System.out.println(names[i]);
        }
    }
}