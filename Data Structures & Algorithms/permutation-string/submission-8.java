class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] chars = new int[26];

        for(int i = 0; i < s1.length(); i++){
            chars[s1.charAt(i) - 'a'] += 1;
        }

        int[] charsSub = new int[26];
        int window = s1.length();

        for(int i = 0; i < s2.length(); i++){
            if(i >= window ) charsSub[s2.charAt(i - window) - 'a'] -= 1;
            charsSub[s2.charAt(i) - 'a'] += 1;
            if(Arrays.equals(chars,charsSub)) return true;
        }

        return false;
    }
}
