/**
 * Problem 4: Best Time to Buy and Sell Stock
 * <p>
 * prices[i] is the price on day i. Buy on one day and sell on a LATER day.
 * Return the largest profit possible, or 0 if no profit can be made.
 * <p>
 * [7, 1, 5, 3, 6, 4]  ->  5  (buy at 1, sell at 6)
 * <p>
 * Goal: O(n) time, O(1) extra space.
 */
public class BuySellStock {

    static int maxProfit(int[] prices) {
        // write your solution here
        /*
        Approach:  1. if selling today beats maxProfit, update maxProfit
            2. if today's price is lower than minPrice, update minPrice
         */

        if (prices.length < 2) {
            // as selling can happen on day 2 only.
            return 0;
        }

        int minPrice = prices[0];
        int maxReturn = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] - minPrice > maxReturn) {
                maxReturn = prices[i] - minPrice;
            } else if (minPrice > prices[i]) {
                minPrice = prices[i];
            }
        }

        return maxReturn;
    }

    public static void main(String[] args) {
        check(new int[]{7, 1, 5, 3, 6, 4}, 5);
        check(new int[]{7, 6, 4, 3, 1}, 0);
        check(new int[]{1, 2, 3, 4, 5}, 4);
        check(new int[]{2, 4, 1}, 2);
        check(new int[]{3, 8, 1, 4}, 5);
        check(new int[]{5}, 0);
        check(new int[]{}, 0);
    }

    private static void check(int[] prices, int expected) {
        int actual = maxProfit(prices);
        System.out.println((actual == expected ? "PASS " : "FAIL ")
                + java.util.Arrays.toString(prices)
                + " expected " + expected + ", got " + actual);
    }
}
