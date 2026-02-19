/*
Task:
Rotate an n x n matrix by 90 degrees clockwise in-place.

Hint:
1) Transpose matrix
2) Reverse each row

Example:
Input:
1 2 3
4 5 6
7 8 9

Output:
7 4 1
8 5 2
9 6 3
*/
package Ques9;
public class RotateMatrix {

    public static void rotate(int[][] m) {

        int n = m.length;

        // transpose
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = m[i][j];
                m[i][j] = m[j][i];
                m[j][i] = temp;
            }
        }

        // reverse rows
        for (int i = 0; i < n; i++) {

            int l = 0, r = n - 1;
            while (l < r) {
                int temp = m[i][l];
                m[i][l] = m[i][r];
                m[i][r] = temp;
                l++; r--;
            }
        }
    }

    public static void main(String[] args) {

        int[][] mat = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        rotate(mat);

        for (int[] row : mat) {
            for (int x : row)
                System.out.print(x + " ");
            System.out.println();
        }
    }
}
