class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
        int price=prices[0];
        for(int i=0;i<prices.length;i++){
           int profit=prices[i]-price;
           if(price>prices[i]) price=prices[i];
           if(profit>max) max=profit;
        }
        return max;
        
    }
}