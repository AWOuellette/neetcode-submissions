class Solution {
    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while(r > l){
            while(r > l && !Character.isLetterOrDigit(s.charAt(r))) r--;
            while(r > l && !Character.isLetterOrDigit(s.charAt(l))) l++;
            if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }
}
