
/**
 * Write a description of class Q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q7
{
    public static void main(String[] args)
    {
        String[][] seats = new String[2][3];

        // Fill first row with names
        seats[0][0] = "Asha";
        seats[0][1] = "Bikash";
        seats[0][2] = "Sita";

        // Second row left empty (null by default)
        System.out.println("Seating Chart");
        System.out.println("Row | Seat1 | Seat2 | Seat3");

        // Print the seating chart
        for (int i = 0; i < seats.length; i++) {
            System.out.print((i + 1) + "\t");

            for (int j = 0; j < seats[i].length; j++) 
            {
                if (seats[i][j] == null) {
                    System.out.print("[empty]\t");
                } else {
                    System.out.print(seats[i][j] + "\t");
                }
            }
            System.out.println();
        }
    }
}