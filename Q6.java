
/**
 * Write a description of class Q6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q6
{
    public static void main(String[] args)
    {
        int[][] marks = new int[2][2];
        marks[0][0] = 80;  // Student 1, Nepali
        marks[0][1] = 75;  // Student 1, English
        marks[1][0] = 90;  // Student 2, Nepali
        marks[1][1] = 85;  // Student 2, English
        
        // Print the table header
        System.out.println("Student Marks Table");
        System.out.println("Student|Nepali|English|Total");
        
        // Print marks for each student and calculate total
        for (int i = 0; i < marks.length; i++) 
        {
            int total = 0;
            System.out.print((i + 1) + "\t");
            for (int j = 0; j < marks[i].length; j++) 
            {
                System.out.print(marks[i][j] + "\t");
                total += marks[i][j];
            }
            System.out.println(total);
        }
} 
}