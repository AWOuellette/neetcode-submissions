class Solution {
    public boolean isPalindrome(String s) {
        List<Character> chars = new ArrayList<>();
        s = s.toLowerCase();
        int len;

        for(char c : s.toCharArray()){
            if((c - '0' >= 0 && c - '0' <= 9) || (c - 'a' >= 0 && c - 'a' <= 25)){
                chars.add(c);
            }
        }

        len = chars.size();
        for(int i = 0; i < len; i++){
            if(chars.get(i) != chars.get(len - i - 1)) return false;
        }

        return true;
    }
}
