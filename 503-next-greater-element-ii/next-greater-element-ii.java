class Solution 
{
    public int[] nextGreaterElements(int[] nums) 
    {
        int n = nums.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i = 2*n - 1; i >= 0; i--)
        {
            while(!stack.isEmpty() && stack.peek() <= nums[i % n])
            {
                stack.pop();
            }
            if(!stack.isEmpty() && i < n)
            {
                result[i] = stack.peek();
            }
            else if(i < n)
            {
                result[i] = -1;
            }
            stack.push(nums[i % n]);
        }
        return result;
    }
}