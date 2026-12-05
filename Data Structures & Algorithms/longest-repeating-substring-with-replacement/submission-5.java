class Solution {
    public int characterReplacement(String s, int k) {
        int max = 0;
        int temp;
        int tempK;
        int start;
        char c;

        for(int i = 0; i < s.length() && s.length() - i - 1 + k >= max; i++){
            c = s.charAt(i);
            temp = 1;
            tempK = k;
            for(int j = i + 1; j < s.length(); j++){
                if(c == s.charAt(j)){
                    temp++;
                }else if(tempK > 0){
                    temp++;
                    tempK--;
                }else{
                    break;
                }
            }
            start = i;
            while(tempK > 0 && start > 0){
                tempK--;
                start--;
                temp++;
            }
            if(temp > max){
                max = temp;
            }
        }

        return max;
    }
}
