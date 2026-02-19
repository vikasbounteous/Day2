package Ques12;

/*
Task:
Given m x n grid:
1 = alive
0 = dead

Apply rules simultaneously:

Live cell:
<2 neighbors -> dies
2 or 3 -> survives
>3 -> dies

Dead cell:
exactly 3 neighbors -> becomes alive

Constraint:
All updates must happen simultaneously.
*/

public class GameOfLife {

    public static void nextGen(int[][] board){

        int m=board.length, n=board[0].length;

        int[][] next=new int[m][n];

        int[] dx={-1,-1,-1,0,0,1,1,1};
        int[] dy={-1,0,1,-1,1,-1,0,1};

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){

                int live=0;

                // count neighbors safely
                for(int d=0;d<8;d++){
                    int ni=i+dx[d];
                    int nj=j+dy[d];

                    if(ni>=0 && ni<m && nj>=0 && nj<n
                       && board[ni][nj]==1)
                        live++;
                }

                // apply rules
                if(board[i][j]==1){
                    if(live==2 || live==3)
                        next[i][j]=1;
                } else {
                    if(live==3)
                        next[i][j]=1;
                }
            }
        }

        // copy back
        for(int i=0;i<m;i++)
            for(int j=0;j<n;j++)
                board[i][j]=next[i][j];
    }

    public static void main(String[] args){

        int[][] board={
                {0,1,0},
                {0,1,0},
                {0,1,0}
        };

        nextGen(board);

        for(int[] r:board){
            for(int x:r)
                System.out.print(x+" ");
            System.out.println();
        }
    }
}
