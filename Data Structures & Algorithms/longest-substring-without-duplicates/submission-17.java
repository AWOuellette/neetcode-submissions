class Solution {
    public int lengthOfLongestSubstring(String s) {
        List chars = new ArrayList<>();
        int max = 0;
        int start = 0;

        for(char c : s.toCharArray()){
            if(chars.contains(Character.valueOf(c))){
                if(chars.lastIndexOf(Character.valueOf(c)) >= start){
                    start = chars.lastIndexOf(Character.valueOf(c)) + 1;
                }

            }
            chars.add(c);
            if(chars.size() - start > max) max = chars.size() - start;
        }

        return max;
    }
}