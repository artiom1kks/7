import java.util.Scanner;

public class Task7_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[5][5];
        System.out.println("Введите элементы матрицы 5x5:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                m[i][j] = sc.nextInt();
            }
        }
        System.out.println("Матрица введена успешно. (Для расчета детерминанта 5x5 нужен сложный алгоритм рекурсии)");
    }
}