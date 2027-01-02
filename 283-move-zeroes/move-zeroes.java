class Solution {
    public void moveZeroes(int[] nums) {
        //brutforce
        // int[] arr = new int[nums.length];
        // int pos = 0;
        // for (int i = 0; i < nums.length; i++) {
        //     if (nums[i] != 0) {
        //         arr[pos] = nums[i];
        //         pos++;
        //     }
        // }
        // for (int k = 0; k < arr.length; k++) {
        //     nums[k] = arr[k];
        // } 
        // approach
        int zeroCount = 0;
        for(int i =0; i<nums.length; i++){
            if(nums[i] == 0){
                zeroCount++;
            }
            else if(zeroCount > 0){
                int temp = nums[i];
                nums[i] = 0;
                nums[i-zeroCount] = temp;
            }
        }
    }
}