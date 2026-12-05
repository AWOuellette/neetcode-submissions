class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int left = 0;
        int[] lastIndex = new int[128];
        Arrays.fill(lastIndex, -1);

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastIndex[c] >= left) {
                left = lastIndex[c] + 1;
            }
            lastIndex[c] = right;
            if (right - left + 1 > max) {
                max = right - left + 1;
            }
        }

        return max;
    }
}