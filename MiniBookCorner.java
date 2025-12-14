import java.text.DecimalFormat;

/**
 * Write a description of class MiniBookCorner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MiniBookCorner
{ 
    public static void main(String[] args) 
    {
        String[] categories = {"Fiction", "Nepali"};
        String[][] titles = {{"Asahamati - 5"},{"Palpasa Cafe"}};
        double[][] prices = {{750.0},{650.0}};
        DecimalFormat df = new DecimalFormat("0.00");
        for (int i=0;i<categories.length;i++) {
            System.out.println("Category: " + categories[i]);
            for (int j=0;j<titles[i].length;j++) {
                if (titles[i][j] != null) {
                    System.out.println("Title: " + titles[i][j]);
                    System.out.println("Price: " + df.format(prices[i][j]));
                }
            }
            System.out.println();
        }
    }
}

