class Solution {
    public int maxProfit(int[] prices) {
        
        int min_Price = Integer.MAX_VALUE;
        int max_profit = 0;

        for(int i = 0 ; i < prices.length ;i++)
        {
            if(prices[i] < min_Price)
            {
                min_Price = prices[i];
            }

            int current_profit = prices[i] - min_Price;

            if(current_profit > max_profit)
            {
                max_profit = current_profit;
            }
        }
        return max_profit;
    }
}
