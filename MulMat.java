import java.util.*;

public class MulMat {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int r1, r2, c1, c2;

        System.out.println("Enter rows and cols for M1:");
        r1 = in.nextInt();
        c1 = in.nextInt();

        System.out.println("Enter rows and cols for M2:");
        r2 = in.nextInt();
        c2 = in.nextInt();

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];

        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible.");
            return;
        }

        System.out.println("Enter elements for Matrix 1:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                A[i][j] = in.nextInt();
            }
        }

        System.out.println("Enter elements for Matrix 2:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                B[i][j] = in.nextInt();
            }
        }

        int[][] C = new int[r1][c2];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                C[i][j] = 0;
                for (int k = 0; k < c1; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        System.out.println("\nMatrix 1 (A):");
        displayMatrix(A, r1, c1);

        System.out.println("\nMatrix 2 (B):");
        displayMatrix(B, r2, c2);

        System.out.println("\nResultant Matrix:");
        displayMatrix(C, r1, c2);

        System.out.println("\nTranspose of Matrix 1:");
        int[][] trans = transposeMatrix(A, r1, c1);
        displayMatrix(trans, c1, r1);
    }

    public static int[][] transposeMatrix(int[][] matrix, int rows, int cols) {
        int[][] temp = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                temp[j][i] = matrix[i][j];
            }
        }
        return temp;
    }

    public static void displayMatrix(int[][] matrix, int rows, int cols) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
