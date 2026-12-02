class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int ans = 0;
        int sum;

        while(l < r){
            sum = Math.min(heights[l],heights[r]) * (r - l);
            if(sum > ans) ans = sum;
            if(heights[l] > heights[r]) r--;
            else if(heights[l] < heights[r]) l++;
            else {
                r--;
                l++;
            };
        }

        return ans;
    }
}
