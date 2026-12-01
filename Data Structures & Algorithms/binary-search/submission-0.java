class Solution {
    public static void main(String[] args) {
        int[] nums = {-1,0,2,4,6,8};
        int target = 4;

        int index = search(nums, target);

        System.out.println(index);


    } 


    public static int search(int[] nums, int target) {
        
        int high = nums.length - 1;
        int low = 0;

        while(low <= high) {
            int middle = low + (high - low) / 2;
            int mValue = nums[middle];

            if(mValue == target) {
                return middle;
            } else if(mValue < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }
}
