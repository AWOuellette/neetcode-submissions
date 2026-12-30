class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        int maxIndex = heights.length;
        int tempArea;
        int[] tempPair = new int[2];
        Deque<int[]> maxHeight = new ArrayDeque<>();

        for(int i = 0; i < heights.length; i++){
            while(!maxHeight.isEmpty() && maxHeight.peek()[0] >= heights[i]){
                tempPair = maxHeight.pop();
                tempArea = tempPair[0] * (i - tempPair[1]);
                if(tempArea > maxArea) maxArea = tempArea;
            }
            if(tempPair[0] >= heights[i]){
                maxHeight.push(new int[]{heights[i],tempPair[1]});
            }else{
                maxHeight.push(new int[]{heights[i],i});
            }
            tempPair = new int[2];
        }

        while(!maxHeight.isEmpty()){
            tempPair = maxHeight.pop();
            tempArea = tempPair[0] * (maxIndex - tempPair[1]);
            if(tempArea > maxArea) maxArea = tempArea;
        }

        return maxArea;
    }
}