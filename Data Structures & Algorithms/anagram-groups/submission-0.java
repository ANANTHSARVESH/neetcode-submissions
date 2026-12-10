class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(String string : strs) {
            char[] sorted = string.toCharArray();
            Arrays.sort(sorted);
            String word = new String(sorted);
            if(!map.containsKey(word)) {
                map.put(word, new ArrayList<>());
            }
            map.get(word).add(string);
            
        }
        return new ArrayList<>(map.values());
    }
}
