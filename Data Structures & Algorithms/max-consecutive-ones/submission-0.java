class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int currentMax = 0;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                currentMax = 0;
            } else {
                currentMax++;
            }
            if(currentMax > max) {
                max = currentMax;
            }
        }
        return max;
    }
}