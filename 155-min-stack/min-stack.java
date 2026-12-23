class MinStack 
{
    Stack<Integer> stack;
    Stack<Integer> minstack;
    public MinStack() 
    {
        stack = new Stack<>();
        minstack = new Stack<>();
    }
    public void push(int value) 
    {
        stack.push(value);
        if(minstack.isEmpty())
        {
            minstack.push(value);
        }
        else
        {
            minstack.push(Math.min(minstack.peek(),value));
        }
    }
    public void pop() 
    {
        if(!stack.isEmpty())
        {
            stack.pop();
            minstack.pop();
        }
    }
    public int top() 
    {
        if(!stack.isEmpty())
        {
            return stack.peek();
        }
        return -1;
    }
    public int getMin() 
    {
        if(!minstack.isEmpty())
        {
            return minstack.peek();
        }
        return -1;
    }
}
/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */