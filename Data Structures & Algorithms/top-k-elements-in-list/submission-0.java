class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        int[] result = new int[k];
        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for(int i = 0; i < k; i++) {
            int biggestFrequency = 0;
            int correspondingNumber = 0;
            for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
                int number = entry.getKey();
                int frequency = entry.getValue();

                if(biggestFrequency < frequency && !set.contains(number)) {
                    biggestFrequency = frequency;
                    correspondingNumber = number;
                }
            }
            result[i] = correspondingNumber;
            set.add(correspondingNumber);
        }
        return result;
    }
}
