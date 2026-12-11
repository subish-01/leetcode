class Solution 
{
    public int scoreOfParentheses(String s) 
    {
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        for(char ch : s.toCharArray())
        {
            if(ch == '(')
            {
                stack.push(0);
            }
            else
            {
                int value = Math.max(2 * stack.pop(),1);
                int score = value + stack.pop();
                stack.push(score);
            }
        }
        return stack.pop();
    }
}