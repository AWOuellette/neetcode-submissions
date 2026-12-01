class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Map<Integer,List<String>> pairs = new HashMap<>();
        List<Integer> temp;
        Arrays.sort(nums);
        int l;
        int r;
        int target;
        for(int i = 0; i < nums.length - 2; i++){
            if(!pairs.containsKey(nums[i])){
                pairs.put(nums[i],new ArrayList<>());
                target = nums[i] * -1;
                l = i + 1;
                r = nums.length - 1;
                while(l < r){
                    if(nums[l] + nums[r] > target) r--;
                    else if(nums[l] + nums[r] < target) l++;
                    else if(nums[l] + nums[r] == target){
                        if(!pairs.get(nums[i]).contains("" + nums[i] + nums[r] + nums[l])){
                            temp = new ArrayList<>();
                            temp.add(nums[i]);
                            temp.add(nums[r]);
                            temp.add(nums[l]);
                            pairs.get(nums[i]).add("" + nums[i] + nums[r] + nums[l]);
                            ans.add(temp);
                            temp = new ArrayList<>();
                        }
                        l++;
                        r--;
                    } 
                }
            }
        }
        return ans;
    }
}
