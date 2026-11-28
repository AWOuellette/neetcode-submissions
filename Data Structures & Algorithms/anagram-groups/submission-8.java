class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> opMap = new HashMap<>();

        for(String str : strs){
            int[] count = new int[26];
            for(Character c : str.toCharArray()){
                count[c - 'a']++;    
            }
            String key = Arrays.toString(count);
            opMap.putIfAbsent(key, new LinkedList<>());
            opMap.get(key).add(str);
        }

        return new ArrayList<>(opMap.values());
    }
}
