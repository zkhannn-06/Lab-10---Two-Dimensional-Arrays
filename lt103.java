import java.util.Scanner;

public class lt103 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int rowsA = 3;
        int colsA = 4;
        int rowsB = 4;
        int colsB = 3;

        int matrixA[][] = new int[rowsA][colsA];
        int matrixB[][] = new int[rowsB][colsB];
        int result[][] = new int[rowsA][colsB];

        System.out.println("Enter elements of 3x4 matrix A:");
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsA; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                matrixA[i][j] = input.nextInt();
            }
        }

        System.out.println("\nEnter elements of 4x3 matrix B:");
        for (int i = 0; i < rowsB; i++) {
            for (int j = 0; j < colsB; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                matrixB[i][j] = input.nextInt();
            }
        }

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                result[i][j] = 0;
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += matrixA[i][k] * matrixB[k][j];
                }
            }
        }

        System.out.println("\nResultant 3x3 matrix after multiplication:");
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        input.close();
    }
}
