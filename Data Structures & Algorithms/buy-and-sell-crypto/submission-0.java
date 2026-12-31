class Solution {
    public int maxProfit(int[] prices) {
        int buy = 0;
        int best = 0;
        for (int sell = 0; sell < prices.length ; sell++) {
            if(prices[sell] > prices[buy]) {
                best = Math.max(best, prices[sell]-prices[buy]);
            } else {
                buy = sell;
            }
        }
        return best;
    }
}
