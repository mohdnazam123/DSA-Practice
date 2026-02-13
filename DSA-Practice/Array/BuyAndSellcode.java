public class BuyAndSellcode {
  public static int buyAndSellcodes(int prices[]) {
    int buyPrice = Integer.MAX_VALUE;
    int maxProfit = 0;

    for(int i=0; i<prices.length; i++){


      if(buyPrice < prices[i]){  //profit 
           int profit = prices[i] - buyPrice;    //today's profit
             maxProfit = Math.max(maxProfit, profit);
      } else {
        buyPrice = prices[i];

      }
    }
    return maxProfit;

  }
  public static void main(String args[]){
    int prices[] = {7, 1, 5, 3,  6, 4};
    System.out.print(buyAndSellcodes(prices));
  }
  
}
  //O(n)





  // 1=> Agar aaj ka price buyprice se jayeda hai is ka matlab hai
  // 2 agar buyprice par stock kharida hai agar sell kiya to profit hoga 
