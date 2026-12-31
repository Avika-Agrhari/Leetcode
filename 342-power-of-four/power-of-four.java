class Solution {
    public boolean isPowerOfFour(int n) {
        // if( n > 0 && (n & (n-1) )== 0){
        //     return true;
        // }
        // return false;
        if(n <= 0){
            return false;
        }
        while(n % 4 == 0){
            n = n/4;
        }
        return (n ==1) ? true : false; 
    }
}