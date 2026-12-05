class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> anagrams = new ArrayList<>();
        
        for(int i = 0; i < strs.length; i++) {
            if(strs[i] == null) {
                continue;
            }
            List<String> group = new ArrayList<>();
            group.add(strs[i]);
            char[] first = strs[i].toCharArray();
            Arrays.sort(first);
            strs[i] = null;
            for(int j = i + 1; j <= strs.length - 1; j++) {
                if(strs[j] == null) {
                    continue;
                }
                char[] second = strs[j].toCharArray();
                Arrays.sort(second);
                if(Arrays.equals(first, second)) {
                    group.add(strs[j]);
                    strs[j] = null;
                }
            }
            anagrams.add(group);
        }
        return anagrams;
    }
}
