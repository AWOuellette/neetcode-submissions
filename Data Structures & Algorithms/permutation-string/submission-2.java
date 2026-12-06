class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] chars = new int[26];

        for(int i = 0; i < s1.length(); i++){
            chars[s1.charAt(i) - 'a'] += 1;
        }

        int[] charsSub;
        int window = s1.length();

        for(int i = 0; i < s2.length() + 1 - window; i++){
            charsSub = new int[26];
            for(int j = i; j < i + window; j++){
                charsSub[s2.charAt(j) - 'a'] += 1;
            }
            if(Arrays.equals(chars,charsSub)) return true;
        }

        return false;
    }
}
