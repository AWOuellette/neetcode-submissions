class Solution {
    public int longestConsecutive(int[] nums) {
        List<Integer> list = new ArrayList<>();
        List<Integer> listFinal = new ArrayList<>();
        int ans = 0;
        int tempSeq = 0;
        int lastNum = 0;

        for(int i = 0; i < nums.length; i++){
            list.add(nums[i]);
        }

        listFinal = list.stream()
                        .distinct()
                        .sorted()
                        .toList();

        for(Integer num : listFinal){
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
