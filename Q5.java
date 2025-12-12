import java.util.Scanner;

/**
 * Write a description of class Q5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q5
{
    public static void main(String[] args)
    {
        String[] districts={"Morang", "Kathmandu","Kaski", "Sindhuli"};
        System.out.println("Districts:");
        for(int i=0;i<districts.length;i++)
        {
            System.out.println((i + 1) + ". " + districts[i]);
        }
        Scanner scan=new Scanner(System.in);
        System.out.println("Number of districts:");
        int n=scan.nextInt();
        scan.nextLine();
        String[] newDistricts=new String[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("Enter name of the district:");
            newDistricts[i]=scan.nextLine();
        }
        System.out.println("Updated District:");
        for(int i=0;i<n;i++)
        {
            System.out.println((i+1) + "." + newDistricts[i]);
        }
        
    }
}