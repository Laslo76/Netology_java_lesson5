import java.util.Random;
import java.util.Scanner;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static final int SIZE = 8;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int[][] colors = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++ ) {
            for (int j = 0; j < SIZE; j++) {
                colors[i][j] = random.nextInt(256);
            }
        }
        outColors(colors);

        System.out.println("Укажите на сколько градусов повернуть матрицу:");
        System.out.println("1.- 90 градусов;");
        System.out.println("2.-180 градусов;");
        System.out.println("3.-270 градусов;");
        int count = scanner.nextInt();
        while (count > 0) {
            colors = transformColors(colors);
            count--;
        }
        outColors(colors);
    }

    private static int[][] transformColors(int[][] colors) {

        int[][] rotatedColors = new int[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++ ) {
            int jj = SIZE - 1 -i;
            for (int j = 0; j < SIZE; j++) {
                rotatedColors[j][jj] = colors[i][j];
            }
        }
        return rotatedColors;
    }

    private static void outColors(int[][] colors) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                // %4d означает, что мы под каждый номер резервируем 4 знака
                // (незанятые будут заполнены пробелами)
                // таким образом, у нас получится ровная таблица
                System.out.format("%4d", colors[i][j]);
            }
            // Переход на следующую строку
            System.out.println();
        }
        System.out.println();
    }
}