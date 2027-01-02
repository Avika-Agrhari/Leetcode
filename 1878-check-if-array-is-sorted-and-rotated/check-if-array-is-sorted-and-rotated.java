class Solution {
    public boolean check(int[] nums) {
        int[] arr = new int[nums.length];
        int pos = 0;
        int ind = -1;;
        for(int i =0; i<nums.length-1; i++){
            if((nums[i] > nums[i+1])){
                ind = i;
                break;
            }
        }
        for(int j = ind+1; j< nums.length; j++){
            arr[pos] = nums[j];
            pos++;
        }
        for(int j = 0; j<=ind; j++){
            arr[pos] = nums[j];
            pos++;
        }
        for(int k =0; k<arr.length-1; k++){
            if(arr[k] > arr[k+1]){
                return false;
            }
        }
        return true;
    }
}