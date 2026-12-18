class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> maxList = new ArrayList<>();
        PriorityQueue<Map.Entry<Integer,Integer>> curMax = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.getValue(), a.getValue())
        );

        int l = 0;
        int r = k - 1;

        for(int i = 0; i < nums.length; i++){
            if(i == r){
                curMax.offer(new AbstractMap.SimpleEntry<>(r, nums[r]));
                maxList.add(curMax.peek().getValue());
                while(curMax.size() > 0 && curMax.peek().getKey() <= l) curMax.poll();
                l++;
                r++;
            }else{
                curMax.offer(new AbstractMap.SimpleEntry<>(i, nums[i]));
            }
        }

        return maxList.stream().mapToInt(Integer::intValue).toArray();    
    }
}