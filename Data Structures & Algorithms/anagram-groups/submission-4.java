class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        char[] cArray;
        Map<Character, Integer> tMap;
        List<String> temp;
        List<List<String>> op = new LinkedList<>();
        Map<String, Map<Character, Integer>> sMap = new HashMap<>();
        Map<Map<Character, Integer>, List<String>> opMap = new HashMap<>();

        for(String str : strs){
            cArray = str.toCharArray();
            tMap = new HashMap<>();
            for(Character c : cArray){
                tMap.merge(c, 1, Integer::sum);    
            }
            sMap.put(str, tMap);
        }

        for(String str : strs){
            if(opMap.containsKey(sMap.get(str))){
                opMap.get(sMap.get(str)).add(str);
            }else{
                temp = new LinkedList<>();
                temp.add(str);
                opMap.put(sMap.get(str),temp);
            }
        }

        for(List<String> ls : opMap.values()){
            op.add(ls);
        }

        return op;
    }
}
