import java.util.Arrays;

public class Exceptions {

    void throwExceptionIfLengthNotFore(int length) throws MyArraySizeException {
        if (length != 4) {
            throw new MyArraySizeException();
        }
    }

    public int identifyingExceptions(String[][] matrix) throws MyArraySizeException, MyArrayDataException {
        throwExceptionIfLengthNotFore(matrix.length);
        int result = 0;
        for (int i = 0; i < matrix.length; i++) {
            throwExceptionIfLengthNotFore(matrix[i].length);
            for (int j = 0; j < matrix[i].length; j++) {
                try {
                    result += Integer.parseInt(matrix[i][j]);
                } catch (NumberFormatException error) {
                    throw new MyArrayDataException(i + 1, j + 1);
                }
            }
        }
        return result;
    }

    static class MyArraySizeException extends Exception {

        public MyArraySizeException() {
            super("Двумерный массив не 4х4.");
        }
    }

    static class MyArrayDataException extends Exception {
        public MyArrayDataException(int x, int y) {
            super("Элемент с индексом [" + x + "," + y + "] не число.");
        }
    }
}

class Main {
    static Exceptions exceptionChecking = new Exceptions();

    public static void main(String[] args) {
        String[][] correctMatrix = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] arraySizeNotRight = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"}
        };

        String[][] errorInArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "A", "12"},
                {"13", "14", "15", "16"}
        };

        printMatrixSum(correctMatrix);
        printMatrixSum(arraySizeNotRight);
        printMatrixSum(errorInArray);

        try {
            String[] array = {"1", "2", "3"};
            array[3] = "5";
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void printMatrixSum(String[][] matrix) {
        try {
            System.out.println(exceptionChecking.identifyingExceptions(matrix));
        } catch (Exceptions.MyArrayDataException e) {
            System.out.println(e.getMessage());
        } catch (Exceptions.MyArraySizeException e) {
            System.out.println(e.getMessage());
        }
    }
}



