class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        int maxIndex = heights.length;
        int tempArea;
        int[] tempPair = new int[2];
        PriorityQueue<int[]> maxHeight = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for(int i = 0; i < heights.length; i++){
            while(!maxHeight.isEmpty() && maxHeight.peek()[0] >= heights[i]){
                tempPair = maxHeight.poll();
                tempArea = tempPair[0] * (i - tempPair[1]);
                if(tempArea > maxArea) maxArea = tempArea;
            }
            if(tempPair[0] >= heights[i]){
                maxHeight.offer(new int[]{heights[i],tempPair[1]});
            }else{
                maxHeight.offer(new int[]{heights[i],i});
            }
            tempPair = new int[2];
        }

        while(!maxHeight.isEmpty()){
            tempPair = maxHeight.poll();
            tempArea = tempPair[0] * (maxIndex - tempPair[1]);
            if(tempArea > maxArea) maxArea = tempArea;
        }

        return maxArea;
    }
}