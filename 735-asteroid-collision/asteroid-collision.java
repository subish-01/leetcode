class Solution 
{
    public int[] asteroidCollision(int[] asteroids) 
    {
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = 0; i < asteroids.length; i++)
        {
            while(!stack.isEmpty() && asteroids[i] < 0 && stack.peek() > 0 && stack.peek() < Math.abs(asteroids[i]))
            {
                stack.pop();
            }
            if(!stack.isEmpty() && asteroids[i] < 0 && stack.peek() > 0)
            {
                if(stack.peek() == Math.abs(asteroids[i]))
                {
                    stack.pop();
                }
            }
            else
            {
                stack.push(asteroids[i]);
            }
        }
        int[] result = new int[stack.size()];
        for(int i = stack.size() - 1; i>= 0; i--)
        {
            result[i] = stack.pop();
        }
        return result;
    }
}