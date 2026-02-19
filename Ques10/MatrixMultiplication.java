package Ques10;

/*
Task:
Multiply two matrices.

If A is m x n and B is n x p,
Result C will be m x p.

Formula:
C[i][j] += A[i][k] * B[k][j]

Constraint:
Check if multiplication possible.
(cols of A must equal rows of B)
*/

public class MatrixMultiplication {

    public static int[][] multiply(int[][] A, int[][] B) {

        int m = A.length;
        int n = A[0].length;
        int n2 = B.length;
        int p = B[0].length;

        if (n != n2)
            throw new IllegalArgumentException(
                "Matrix multiplication not possible: A columns != B rows");

        int[][] C = new int[m][p];

        for (int i = 0; i < m; i++)
            for (int j = 0; j < p; j++)
                for (int k = 0; k < n; k++)
                    C[i][j] += A[i][k] * B[k][j];

        return C;
    }

    public static void main(String[] args) {

        int[][] A = {
                {1,2},
                {3,4}
        };

        int[][] B = {
                {5,6},
                {7,8}
        };

        int[][] C = multiply(A,B);

        for (int[] row : C) {
            for (int x : row)
                System.out.print(x + " ");
            System.out.println();
        }
    }
}

