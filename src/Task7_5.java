import java.util.Scanner;

public class Task7_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Размер матрицы: ");
        int n = sc.nextInt();
        int[][] a = new int[n][n];
        int[][] b = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = i + j; // пример заполнения
                b[j][i] = a[i][j]; // транспонирование
            }
        }
        System.out.println("Матрица перевернута (транспонирована).");
    }
}