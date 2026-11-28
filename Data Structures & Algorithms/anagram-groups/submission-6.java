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
            opMap.putIfAbsent(tMap, new LinkedList<>());
            opMap.get(tMap).add(str);
        }

        return new ArrayList<>(opMap.values());
    }
}
