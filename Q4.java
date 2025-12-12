import java.util.Scanner;

/**
 * Write a description of class Q4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q4
{
    public static void main(String[] args)
    {
        int [] score={10,20,30,40,50};
        System.out.println("Score of 5 subjects:");
        
        for(int i=0;i<score.length;i++)
        {
            System.out.println(score[i]);
        }
        int sum=0;
        for(int j=0;j<score.length;j++)
        {
            sum=sum+score[j];
        }
        System.out.println(sum);
        
        int avg=0;
        for(int k=0;k<score.length;k++)
        {
            avg=sum/score.length;
        }
        System.out.println(avg);
        
        int highest=score[0];
        int lowest=score[0];
        for (int l=0;l<score.length;l++)
        {
            if (score[l] > highest)
              highest = score[l];  
            
            if (score[l] < lowest)
              lowest = score[l];
        }
        System.out.println("Highest score:" +highest);
        System.out.println("Lowest score:" +lowest);
        
       //dynamic
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter number of subjects: ");
        int n = scan.nextInt();

        int[] newScores = new int[n];
        System.out.println("Enter the scores:");

        for (int i = 0; i < n; i++) {
            System.out.print("Score for subject " + (i + 1) + "n: ");
            newScores[i] = scan.nextInt();
        }
        
        //print
        
        System.out.println("Updated Scores:");
        for (int i = 0; i < newScores.length; i++) 
        {
            System.out.println("Subject " + (i + 1) + ": " + newScores[i]);
        }
    }
}
     