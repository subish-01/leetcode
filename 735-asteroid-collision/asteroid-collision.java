class Solution 
{
    public int[] asteroidCollision(int[] asteroids) 
    {
        ArrayList<Integer> list = new ArrayList<>();
        for(int ast : asteroids)
        {
            list.add(ast);
        }
        int i = 0;
        while(i < list.size() - 1)
        {
            int a = list.get(i);
            int b = list.get(i + 1);
            if(a > 0 && b < 0)
            {
                if(a < Math.abs(b))
                {
                    list.remove(i);
                    if(i > 0)
                    {
                        i--;
                    }
                }
                else if(Math.abs(b) < a)
                {
                    list.remove(i+1);
                }
                else
                {
                    list.remove(i+1);
                    list.remove(i);
                    if(i > 0)
                    {
                        i--;
                    }
                }
            }
            else
            {
                i++;
            }
        }
        int[] result = new int[list.size()];
        int indx = 0;
        for(int num : list)
        {
            result[indx++] = num;
        }
        return result;
    }
}