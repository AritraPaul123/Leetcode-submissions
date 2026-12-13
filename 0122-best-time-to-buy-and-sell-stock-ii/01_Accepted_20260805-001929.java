class Solution {
    public int maxProfit(int[] prices) {
        int buyPrice=0, profit=0;
        boolean stockBought=false;
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                if(!stockBought){
                    buyPrice=prices[i-1];
                    stockBought=true;
                }
            }else if(prices[i]<prices[i-1]){
                if(stockBought){
                    profit+=prices[i-1]-buyPrice;
                    stockBought=false;
                }
            }
        }
        if(stockBought){
            profit+=prices[prices.length-1]-buyPrice;
            stockBought=false;
        }
        return profit;
    }
}