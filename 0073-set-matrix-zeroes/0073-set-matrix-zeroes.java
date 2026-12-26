class Solution {
    public void setZeroes(int[][] matrix) {
        boolean fcz = false;
        boolean frz = false;
        int c = matrix[0].length;
        int r = matrix.length;
        for(int i=0; i<c;i++){
            if(matrix[0][i]==0){
                frz=true;
            }
        }
        for(int i=0; i<r;i++){
            if(matrix[i][0]==0){
                fcz=true;
            }
        }
        for(int i=1;i<r;i++){
            for(int j=1;j<c;j++){
                if(matrix[i][j]==0){
                    matrix[0][j]=0;
                    matrix[i][0]=0;
                }
            }
        }
        for(int i=1;i<r;i++){
            for(int j=1;j<c;j++){
                if(matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
        }
        for(int i=1;i<r;i++){
            for(int j=1;j<c;j++){
                if(matrix[i][0]==0){
                    matrix[i][j]=0;
                }
            }
        }
        if (frz) {
            for (int j = 0; j < c; j++) {
                matrix[0][j] = 0;
            }
        }
        if (fcz) {
            for (int i = 0; i < r; i++) {
                matrix[i][0] = 0;
            }
        }

    }
}