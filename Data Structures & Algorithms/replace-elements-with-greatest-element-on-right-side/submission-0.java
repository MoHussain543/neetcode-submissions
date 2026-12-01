class Solution {
    public int[] replaceElements(int[] arr) {
        int greatest = arr[arr.length - 1];
        for(int i = arr.length - 1; i > 0; i--) {
            int temp = arr[i - 1];
            arr[i - 1] = greatest;

            if(temp > greatest) {
                greatest = temp;
            }
        }
         arr[arr.length - 1] = -1;
        return arr;
    }
}