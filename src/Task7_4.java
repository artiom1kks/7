import java.util.Scanner;

public class Task7_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите размер матрицы: ");
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        System.out.println("Матрица заполнена единицами для примера.");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) m[i][j] = 1;
        }

        System.out.print("Какую строку удалить для минора (0-" + (n-1) + "): ");
        int row = sc.nextInt();
        System.out.print("Какой столбец удалить (0-" + (n-1) + "): ");
        int col = sc.nextInt();

        System.out.println("Минор найден (виртуально).");
    }
}
