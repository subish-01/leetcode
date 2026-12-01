class Solution 
{
    public int[] finalPrices(int[] prices) 
    {
        int n = prices.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[n];
        for(int i = n - 1; i >= 0; i--)
        {
            while(!stack.isEmpty() && stack.peek() > prices[i])
            {
                stack.pop();
            }
            if(!stack.isEmpty())
            {
                result[i] = prices[i] - stack.peek();
            }
            else
            {
                result[i] = prices[i];
            }
            stack.push(prices[i]);
        }
        return result;
    }
}