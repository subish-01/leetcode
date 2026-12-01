class Solution 
{
    public int[] finalPrices(int[] prices) 
    {
        int[] result = new int[prices.length];
        for(int i = 0; i < prices.length; i++)
        {
            boolean discount = false;
            for(int j = i + 1; j < prices.length; j++)
            {
                if(prices[j] <= prices[i])
                {
                    result[i] = prices[i] - prices[j];
                    discount = true;
                    break;
                }
            }
            if(!discount)
            {
                result[i] = prices[i];
            }
        }
        return result;
    }
}