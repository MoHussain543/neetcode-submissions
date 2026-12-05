class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(int i = 0; i < strs.length; i++) {
            char[] charArray = strs[i].toCharArray();
            Arrays.sort(charArray);
            String sorted = new String(charArray);

            if(!map.containsKey(sorted)) {
                List<String> group = new ArrayList<>();
                group.add(strs[i]);
                map.put(sorted, group);
            } else {
                map.get(sorted).add(strs[i]);
            }
        }
        return new ArrayList<>(map.values());
    }
}
