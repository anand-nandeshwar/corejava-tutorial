package programs.logical;

/**
 * Problem: You are given stock prices. You can buy once and sell once. Find the maximum profit.
 * Input: {7, 1, 5, 3, 6, 4}
 * Output: 5 (Buy at 1, sell at 6).
 */
public class MaxStockPrice {

    public static int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {

            if (price < minPrice) {
                minPrice = price;
            }

            int profit = price - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = {10, 7, 5, 3, 4, 6};

        System.out.println(maxProfit(prices));
    }
}
