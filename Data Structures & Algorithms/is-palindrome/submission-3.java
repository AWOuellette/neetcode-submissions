class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s.replaceAll("[^a-z0-9]", "");
        List<Character> chars = s.chars()
                                .mapToObj(c -> (char) c)
                                .toList();
        int len = chars.size();

        for(int i = 0; i < len; i++){
            if(chars.get(i) != chars.get(len - i - 1)) return false;
        }

        return true;
    }
}
