class Solution {
    public int wiggleMaxLength(int[] nums) {
        int prevdiff = 0;
        int count = 1;
        for(int i =1; i<nums.length; i++){
            int currdiff = nums[i] - nums[i-1];
            if((currdiff > 0 && prevdiff <= 0) || (currdiff < 0 && prevdiff >=0)){
                count++;
                prevdiff = currdiff;
            }
        }
        return count;
    }
}