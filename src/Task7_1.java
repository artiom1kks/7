public class Task7_1 {
    public static void main(String[] args) {
        int[][] triangle = new int[5][];
        // Заполняем
        for (int i = 0; i < triangle.length; i++) {
            triangle[i] = new int[i + 1];
            for (int j = 0; j <= i; j++) {
                triangle[i][j] = j + 1;
            }
        }
        // Выводим прямо
        System.out.println("Прямая пирамида:");
        for (int i = 0; i < triangle.length; i++) {
            for (int j = 0; j < triangle[i].length; j++) {
                System.out.print(triangle[i][j] + " ");
            }
            System.out.println();
        }
    }
}