class Solution 
{
    public String resultingString(String s) 
    {
        Stack<Character> stack = new Stack<>();
        for(char ch : s.toCharArray())
        {
            if(!stack.isEmpty() && Math.abs(ch - stack.peek()) == 1)
            {
                stack.pop();
            }
            else if(!stack.isEmpty() && (ch == 'z' && stack.peek() == 'a' || ch == 'a' && stack.peek() == 'z'))
            {
                stack.pop();
            }
            else
            {
                stack.push(ch);
            } 
        }
        StringBuilder sb = new StringBuilder();
        for(char ch : stack)
        {
            sb.append(ch);
        }
        return sb.toString();
    }
}