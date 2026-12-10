class Solution {
    public int maxProfit(int[] prices) {
        int min_buy=prices[0];
        int maxProfit=0;
        for(int day=0;day<prices.length;++day){
            int cost=prices[day]-min_buy;
            maxProfit=Math.max(maxProfit,cost);
            min_buy=Math.min(min_buy,prices[day]);
        }
        return maxProfit;
    }
}