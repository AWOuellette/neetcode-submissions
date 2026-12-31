class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l = 0;
        int r = matrix.length;

        while(r - l > 1){
            int i = (r - l) / 2 + l;
            if(matrix[i][0] == target) return true;
            else if(matrix[i][0] < target) l = i;
            else r = i;
        }

        int row = l;
        l = 0;
        r = matrix[0].length - 1;

        while(l <= r){
            int i = (r - l) / 2 + l;
            if(matrix[row][i] == target) return true;
            else if(matrix[row][i] < target) l = i + 1;
            else r = i - 1;
        }

        return false;
    }
}
