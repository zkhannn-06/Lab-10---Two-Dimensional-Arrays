import java.util.Scanner;

public class lt102 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int rows = 3;
        int cols = 4;
        int arr[][] = new int[rows][cols];

        System.out.println("Enter elements for a 3x4 array:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                arr[i][j] = input.nextInt();
            }
        }

        int maxRowPrimes = 0;
        int maxRowIndex = 0;

        for (int i = 0; i < rows; i++) {
            int primeCount = 0;
            for (int j = 0; j < cols; j++) {
                if (isPrime(arr[i][j])) {
                    primeCount++;
                }
            }
            if (i == 0 || primeCount > maxRowPrimes) {
                maxRowPrimes = primeCount;
                maxRowIndex = i;
            }
        }

        int maxColPrimes = 0;
        int maxColIndex = 0;

        for (int j = 0; j < cols; j++) {
            int primeCount = 0;
            for (int i = 0; i < rows; i++) {
                if (isPrime(arr[i][j])) {
                    primeCount++;
                }
            }
            if (j == 0 || primeCount > maxColPrimes) {
                maxColPrimes = primeCount;
                maxColIndex = j;
            }
        }

        System.out.println("\nRow with maximum prime numbers: Row " + maxRowIndex + " (" + maxRowPrimes + " primes)");
        System.out.println("Column with maximum prime numbers: Column " + maxColIndex + " (" + maxColPrimes + " primes)");

        input.close();
    }

    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
