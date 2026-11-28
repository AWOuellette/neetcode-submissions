class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];
        int totalProduct = 1;

        List<Integer> zeros = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != 0){
                totalProduct *= nums[i];
            }else{
                zeros.add(i);
            }
        }

        if(zeros.size() > 1){
            for(int i = 0; i < nums.length; i++){
                output[i] = 0;
            }
        }else if(zeros.size() == 1){
            for(int i = 0; i < nums.length; i++){
                if(i != zeros.get(0)){
                    output[i] = 0;
                }else{
                    output[i] = totalProduct;
                }
            }
        }else{
            for(int i = 0; i < nums.length; i++){
                output[i] = totalProduct / nums[i];
            }
        }

        return output;
    }
}  
