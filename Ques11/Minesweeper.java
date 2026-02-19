package Ques11;

/*
Task:
Given m x n grid with:
'M' = mine
'E' = empty

Replace every 'E' with count of adjacent mines
(check 8 directions: horizontal, vertical, diagonal)

Focus:
Avoid ArrayIndexOutOfBoundsException with boundary checks.
*/

public class Minesweeper {

    public static char[][] generate(char[][] board) {

        int m = board.length;
        int n = board[0].length;

        // 8 directions
        int[] dx = {-1,-1,-1,0,0,1,1,1};
        int[] dy = {-1,0,1,-1,1,-1,0,1};

        char[][] result = new char[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){

                if(board[i][j]=='M'){
                    result[i][j]='M';
                    continue;
                }

                int count=0;

                for(int d=0; d<8; d++){
                    int ni=i+dx[d];
                    int nj=j+dy[d];

                    // SAFE boundary check
                    if(ni>=0 && ni<m && nj>=0 && nj<n
                       && board[ni][nj]=='M')
                        count++;
                }

                result[i][j]=(char)(count+'0');
            }
        }

        return result;
    }

    public static void main(String[] args){

        char[][] board={
                {'E','M','E'},
                {'E','E','M'},
                {'M','E','E'}
        };

        char[][] res=generate(board);

        for(char[] row:res){
            for(char c:row)
                System.out.print(c+" ");
            System.out.println();
        }
    }
}
