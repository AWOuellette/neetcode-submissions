class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;

        while(l <= r){
            int v = (r - l) / 2 + l;
            if(nums[v] == target) return v;
            else if(nums[v] > target) r = v - 1;
            else l = v + 1;
        }

        return -1;
    }
}
