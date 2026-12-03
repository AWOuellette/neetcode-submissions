class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0, min = 100;

        for(int price : prices){
            if(price < min) min = price;
            if(price - min > ans) ans = price - min;
        }

        return ans;
    }
}
