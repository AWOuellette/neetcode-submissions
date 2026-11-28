class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        Map<Character,Integer> sMap = new HashMap<>();
        Map<Character,Integer> tMap = new HashMap<>();


        for(int i = 0; i < sArray.length; i++){
            sMap.merge(sArray[i], 1, Integer::sum);
            tMap.merge(tArray[i], 1, Integer::sum);
        }

        for(Map.Entry<Character, Integer> entry : sMap.entrySet()){
            if(!entry.getValue().equals(tMap.getOrDefault(entry.getKey(),0))){
                return false;
            }
        }

        return true;
    }
}
