class Solution {
    public boolean checkInclusion(String s1, String s2) {
        char[] charsS1 = s1.toCharArray();
        Arrays.sort(charsS1);
        String orderedS1 = String.valueOf(charsS1);
        char[] charsSub;
        String orderedSub;
        int window = s1.length();

        for(int i = 0; i < s2.length() + 1 - window; i++){
            charsSub = s2.toCharArray();
            charsSub = Arrays.copyOfRange(charsSub, i, i + window);
            Arrays.sort(charsSub);
            orderedSub = String.valueOf(charsSub);
            if(orderedS1.equals(orderedSub)) return true;
        }

        return false;
    }
}
