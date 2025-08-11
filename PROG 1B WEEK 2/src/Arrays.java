import java.util.Scanner;
public class Arrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Declare and enter the numbers
        int[][] numbers = {{20,50,10}, {80,25,15}, {60,100,35}, {40,75,45}};

        for (int[] row : numbers) {
            for (int i : row) {
                System.out.print(i + "\t");

            }
            System.out.println();

        }
    }
}






