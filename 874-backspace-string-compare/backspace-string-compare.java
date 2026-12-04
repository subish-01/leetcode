class Solution 
{
    public boolean backspaceCompare(String s, String t) 
    {
        return backspace(s).equals(backspace(t));
    }
    public String backspace(String str)
    {
        Deque<Character> stack = new ArrayDeque<>();
        for(char ch : str.toCharArray())
        {
            if(ch == '#')
            {
                if(!stack.isEmpty())
                {
                    stack.pop();
                }
            }
            else
            {
                stack.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty())
        {
            sb.append(stack.pollLast());
        }
        return sb.toString();
    }
}