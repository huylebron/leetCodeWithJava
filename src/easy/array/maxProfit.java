package easy.array;

public class maxProfit {

    public int maxProfit ( int[] prices) {
        int maxProfit = 0 ;
        int minPrice = Integer.MAX_VALUE;
        for ( int i = 0 ; i < prices.length ; i++) {
            minPrice = Math.min(minPrice , prices[i]);
            int val = prices[i] - minPrice ;
            maxProfit = Math.max(maxProfit,val);
        }

        return maxProfit;
    }
    public static void main(String[] args) {
        maxProfit sol = new maxProfit();
        int[] prices = {7 , 1,5,3,4,6};
        int res = sol.maxProfit(prices);
        System.out.println(res);


    }
}