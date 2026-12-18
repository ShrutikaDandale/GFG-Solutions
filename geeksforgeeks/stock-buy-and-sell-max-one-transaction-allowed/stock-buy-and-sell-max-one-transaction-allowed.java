class Solution {
    public int maxProfit(int[] prices) {
        // Code here
        
        int maxProfit = 0;
        int buyprice = Integer.MAX_VALUE;
        
        for(int i=0; i<prices.length; i ++){
            if(buyprice < prices[i]){
                int profit = prices[i] - buyprice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyprice = prices[i];
            }
            
        }
        return maxProfit;
    }
}