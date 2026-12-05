class Solution {
    public int lengthOfLongestSubstring(String s) {
        List<Character> chars = new ArrayList<>();
        int max = 0;

        for(char c : s.toCharArray()){
            if(chars.contains(c)){
                chars = new ArrayList<>(chars.subList(chars.indexOf(c) + 1, chars.size()));
                chars.add(c);
            }else{
                chars.add(c);
                if(chars.size() > max) max = chars.size();
            }
        }

        return max;
    }
}