class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;

        while(r - l > 1){
            int v = (r - l) / 2 + l;
            if(nums[v] == target) return v;
            else if(nums[v] > target) r = v;
            else l = v;
        }

        if(nums[l] == target) return l;
        if(nums[r] == target) return r;

        return -1;
    }
}
