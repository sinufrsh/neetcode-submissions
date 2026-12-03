class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;

        for(int i=0;i<prices.length-1;i++){
            //int profit=0;
            for(int j=i+1;j<prices.length;j++){
                maxprofit=Math.max(maxprofit,prices[j]-prices[i]);
            }
        }
        return maxprofit;
    }
}
