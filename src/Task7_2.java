import java.util.Random;

public class Task7_2 {
    public static void main(String[] args) {
        double[][] matrix = new double[3][3];
        Random rand = new Random();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = rand.nextInt(100) + 1;
                if (i % 2 != 0 || j % 2 != 0) {
                    matrix[i][j] = Math.sqrt(matrix[i][j]);
                }
                System.out.printf("%.2f  ", matrix[i][j]);
            }
            System.out.println();
        }
    }
}