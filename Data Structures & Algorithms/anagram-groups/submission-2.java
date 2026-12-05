class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();

        for(int i = 0; i < strs.length; i++) {
            int[] frequency = new int[26];

            for(int j = 0; j < strs[i].length(); j++) {
                frequency[strs[i].charAt(j) - 'a']++;
            }

            if(map.containsKey(Arrays.toString(frequency))) {
                map.get(Arrays.toString(frequency)).add(strs[i]);
            } else {
                 List<String> list = new ArrayList<>();
                list.add(strs[i]);
                map.put(Arrays.toString(frequency), list);
            }
        }
        return new ArrayList<>(map.values());
    }
}
