class Solution {
    public int maxProfit(int[] prices) {
        int minBuy = Integer.MAX_VALUE;
        int maxReturn = 0;

        for (int sell = 0; sell < prices.length; sell++) {
            minBuy = Math.min(minBuy, prices[sell]);
            maxReturn = Math.max(maxReturn, prices[sell] - minBuy);
        }

        return maxReturn;
    }
}
