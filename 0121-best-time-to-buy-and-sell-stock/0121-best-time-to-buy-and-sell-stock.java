class Solution {
    public int maxProfit(int[] prices) {
        int max_profit = 0;
        int min_price = Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++){
            if(prices[i] < min_price){
                min_price = prices[i];
            }
            int profit = prices[i] - min_price;
            max_profit = Math.max(profit,max_profit);
        }
        return max_profit;
    }
}