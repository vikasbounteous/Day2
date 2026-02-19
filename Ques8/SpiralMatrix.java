package Ques8;

/*
Task:
Given an m x n matrix, return elements in spiral order.

Example:
Input:
1 2 3
4 5 6
7 8 9

Output:
[1,2,3,6,9,8,7,4,5]

Focus:
Use four boundaries: top, bottom, left, right.
*/

import java.util.*;

public class SpiralMatrix {

    public static List<Integer> spiral(int[][] mat) {

        List<Integer> res = new ArrayList<>();

        int top = 0, bottom = mat.length - 1;
        int left = 0, right = mat[0].length - 1;

        while (top <= bottom && left <= right) {

            // left → right
            for (int i = left; i <= right; i++)
                res.add(mat[top][i]);
            top++;

            // top → bottom
            for (int i = top; i <= bottom; i++)
                res.add(mat[i][right]);
            right--;

            if (top <= bottom) {
                // right → left
                for (int i = right; i >= left; i--)
                    res.add(mat[bottom][i]);
                bottom--;
            }

            if (left <= right) {
                // bottom → top
                for (int i = bottom; i >= top; i--)
                    res.add(mat[i][left]);
                left++;
            }
        }
        return res;
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        System.out.println(spiral(matrix));
    }
}

