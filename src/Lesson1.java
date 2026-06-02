import java.util.Arrays;

public class Lesson1 {

    public static void main(String[] args) {
        System.out.println("\nЗадача 1");
        printThreeWords();
        System.out.println("\nЗадача 2");
        checkSumSign();
        System.out.println("\nЗадача 3");
        printColor();
        System.out.println("\nЗадача 4");
        compareNumbers();
        System.out.println("\nЗадача 5");
        isSumWithinInterval(5, 5);
        System.out.println("\nЗадача 6");
        printNumberPositiveOrNegative(-10);
        System.out.println("\nЗадача 7");
        isNegative(-120);
        System.out.println("\nЗадача 8");
        repeatPrintText("Кошка", 4);
        System.out.println("\nЗадача 9");
        isLeapYear(2000);
        System.out.println("\nЗадача 10");
        reverseNumbers();
        System.out.println("\nЗадача 11");
        fillEmptyArray();
        System.out.println("\nЗадача 12");
        multiplyNumbersLessSix();
        System.out.println("\nЗадача 13");
        fillDiagonalOfMatrix();
        System.out.println("\nЗадача 14");
        createFilledArray(3, 5);
    }

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = 5;
        int b = -5;
        int sum = a + b;

        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = -119;

        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Жетлый");
        } else {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers() {
        int a = 244;
        int b = 56;

        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static boolean isSumWithinInterval(int a, int b) {
        int sum = a + b;
        boolean result = (sum >= 10 && sum <= 20);
        System.out.println(result);
        return result;
    }

    public static void printNumberPositiveOrNegative(int a) {
        System.out.println((a >= 0) ? "Положительное" : "Отрицательное");
    }

    public static boolean isNegative(int a) {
        boolean result = a < 0;
        System.out.println(result);
        return result;
    }

    public static void repeatPrintText(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    public static boolean isLeapYear(int a) {
        boolean result = (a % 400 == 0) || (a % 4 == 0 && a % 100 != 0);
        System.out.println(result);
        return result;
    }

    public static void reverseNumbers() {
        int[] arr = {1, 0, 1, 0, 1, 0, 0, 0, 1, 1, 0};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                arr[i] = 0;
            } else {
                arr[i] = 1;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

    public static void fillEmptyArray() {
        int[] arr = new int[100];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }

        System.out.println(Arrays.toString(arr));
    }

    public static void multiplyNumbersLessSix() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

    public static void fillDiagonalOfMatrix() {
        int size = 5;
        int[][] matrix = new int[size][size];

        for (int i = 0; i < matrix.length; i++) {
            int[] one = matrix[i];
            for (int j = 0; j < one.length; j++) {
                if (i == j || i + j == size - 1) {
                    one[j] = 1;
                }
            }
        }

        for (int[] ints : matrix) {
            System.out.println(Arrays.toString(ints));
        }
    }

    public static int[] createFilledArray(int len, int initialValue) {
        int[] arr = new int[len];
        Arrays.fill(arr, initialValue);
        System.out.println(Arrays.toString(arr));
        return arr;
    }
}