class Solution {
    public void setZeroes(int[][] matrix) {
        int [][] mat = new int [matrix.length][matrix[0].length];
        for(int i =0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                mat[i][j] = matrix[i][j];
                
            }
        }
        for(int i =0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                if(matrix[i][j]==0){
                    matrixsetzero(i,j,mat);
                }
            }
        }
        for(int i =0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                matrix[i][j] = mat[i][j];
                
            }
        }
    }
    public void matrixsetzero(int r, int c, int[][] ans){
        for(int i = 0; i< ans.length;i++){
            ans[i][c] = 0;
        }
        for(int i = 0; i< ans[0].length; i++){
            ans[r][i] = 0;
        }
    }
}