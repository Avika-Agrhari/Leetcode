class Solution {
    public int singleNumber(int[] nums) {
       HashMap<Integer, Integer> hm = new HashMap<>();
       for(int i =0; i<nums.length; i++){
            hm.put(nums[i], hm.getOrDefault(nums[i] , 0)+1);
       } 
       for(int j : hm.keySet()){
        if(hm.get(j) == 1){
            return j;
        }
       }
       return -1;
    }
}