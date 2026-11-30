class Solution {
    public int regionsBySlashes(String[] grid) {

        int n = grid.length;
        int size = n*3;

        int[][] mat = new int[size][size];

        for(int i=0; i<grid.length;i++){
            for(int j=0; j<grid.length; j++){
                char ch = grid[i].charAt(j);
                if(ch=='/'){
                    mat[i*3][j*3+2] = 1;
                    mat[i*3+1][j*3+1] = 1;
                    mat[i*3+2][j*3] = 1;
                }

                if(ch=='\\'){
                     mat[i*3][j*3] = 1;
                    mat[i*3+1][j*3+1] = 1;
                    mat[i*3+2][j*3+2] = 1;

                }
            }
        }
        int cnt = 0;

        for(int i=0; i<mat.length; i++){
            for(int j=0; j< mat[0].length; j++){
               if(mat[i][j]==0){
                dfs(mat, i, j);
                cnt++;
               } 
            }
        }
        return cnt;
        
    }
    public void dfs(int[][] mat, int r, int c){
        if(r<0|| r>=mat.length|| c<0|| c>=mat[0].length||mat[r][c]!=0){
            return;
        }
        mat[r][c] = 5;
        dfs(mat, r+1, c);
        dfs(mat, r-1, c);
        dfs(mat, r, c+1);
        dfs(mat, r, c-1);
    }
}