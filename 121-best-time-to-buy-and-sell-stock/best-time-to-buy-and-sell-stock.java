class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int diff = 0;
        int i = 0;
        int j = i+1;
        while(j < prices.length){
            if(prices[i] < prices[j]){
                diff = prices[j] - prices[i];
                max = Math.max(max, diff);
            }
            else{
                i=j;
            }
            j++;
        }
        return max;
    }
}