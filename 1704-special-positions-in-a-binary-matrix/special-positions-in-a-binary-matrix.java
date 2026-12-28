class Solution {
    public int numSpecial(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int ans = 0;
        int[] rowCount = new int[n];
        int[] columnCount = new int[m];

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){

                if(mat[i][j] == 1){
                    rowCount[i]++;
                    columnCount[j]++;
                }
            }
        }

       for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(mat[i][j] == 0) continue;

                if(mat[i][j] == 1 && rowCount[i] == 1 && columnCount[j] == 1){
                   ans++;
                }
            }
        }

        return ans;
    }
}