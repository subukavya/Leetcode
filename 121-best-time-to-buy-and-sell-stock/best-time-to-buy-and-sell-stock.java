class Solution {
    public int maxProfit(int[] prices) {
        int minprice=prices[0];
        int maxprof=0;
        for(int i=1;i<prices.length;i++){
            int profit=prices[i]-minprice;
            maxprof=Math.max(maxprof,profit);
            minprice=Math.min(minprice,prices[i]);
        }
        return maxprof;
    }
   
}