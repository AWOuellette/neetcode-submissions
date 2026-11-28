class Solution {
    public int longestConsecutive(int[] nums) {
        List<Integer> list = Arrays.stream(nums).boxed().toList();
        int ans = 0;
        int tempSeq = 0;
        int lastNum = 0;

        list = list.stream()
                    .distinct()
                    .sorted()
                    .toList();

        for(Integer num : list){
            if(ans == 0){
                ans = 1;
                tempSeq = 1;
            }else{
                if(num == (lastNum + 1)){
                    tempSeq++;
                    if(ans < tempSeq){
                        ans = tempSeq;
                    }
                }else{
                    tempSeq = 1;
                }
            }
            lastNum = num;
        }

        return ans;
    }
}
