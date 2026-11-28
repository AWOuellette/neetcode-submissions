class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Character, Integer> tMap;
        Map<Map<Character, Integer>, List<String>> opMap = new HashMap<>();

        for(String str : strs){
            tMap = new HashMap<>();
            for(Character c : str.toCharArray()){
                tMap.merge(c, 1, Integer::sum);    
            }
            opMap.putIfAbsent(tMap, new LinkedList<>());
            opMap.get(tMap).add(str);
        }

        return new ArrayList<>(opMap.values());
    }
}
