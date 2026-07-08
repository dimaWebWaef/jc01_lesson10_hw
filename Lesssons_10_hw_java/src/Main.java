import by.uacadime.java.lesosns10.homework.*;

public class Main {
    public static void main(String[] args) {

        Time t = new Time(10, 20, 30);
        System.out.println("Было: " + t);

        t.setHour(25);
        System.out.println("После setHour(25): " + t.getHour());

        t.setHour(10);

        t.addSeconds(40);
        System.out.println("+40 сек: " + t);
//
        t.addMinutes(50);
        System.out.println("+50 мин: " + t);

        t.addHours(5);
        System.out.println("+5 часов: " + t);

        t.addHours(20);
        System.out.println("+20 часов: " + t);
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[] maxValues = maxInRows(matrix);

        // Вывод: 3 6 9
        for (int value : maxValues) {
            System.out.print(value + " ");
        }
    }

    public static int[] maxInRows(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return new int[0];
        }

        int rows = matrix.length;
        int[] result = new int[rows];

        for (int i = 0; i < rows; i++) {
            int max = matrix[i][0];
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            result[i] = max;
        }
        return result;
    }

    public static int sumOfDiagonals(int[][] matrix) {
        int n = matrix.length;

        if (n == 0) {
            return 0;
        }

        int sum = 0;

        for (int i = 0; i < n; i++) {

            sum += matrix[i][i];


            sum += matrix[i][n - 1 - i];
        }


        if (n % 2 == 1) {
            int centerIndex = n / 2;
            sum -= matrix[centerIndex][centerIndex];
        }
        return sum;
    }

    public static boolean isSymmetric(int[][] matrix) {

        if (matrix == null) {
            return false;
        }

        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length != n) {
                return false;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    return false;
                }
            }
        }

        return true;
    }





}





