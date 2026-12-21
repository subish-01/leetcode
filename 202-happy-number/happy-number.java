class Solution 
{
    public boolean isHappy(int n) 
    {
        if(n == 1)
        {
            return true;
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        while(n != 1)
        {
            if(map.containsKey(n))
            {
                return false;
            }
            map.put(n,1);
            int square_sum = 0;
            while(n > 0)
            {
                int rem = n % 10;
                square_sum = square_sum + (rem*rem);
                n/=10;
            }
            n = square_sum;
        }
        return true;
    }
}