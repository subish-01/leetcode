class Solution 
{
    public String kthDistinct(String[] arr, int k) 
    {
        HashMap<String,Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++)
        {
            map.put(arr[i],map.getOrDefault(arr[i],0) + 1);
        }
        if(map.size() < k)
        {
            return new String();
        }
        int distinct = 0;
        for(int i = 0; i < arr.length; i++)
        {
            String str = arr[i];
            if(map.get(str) == 1)
            {
                distinct++;
                if(distinct == k)
                {
                    return new String(str);
                }
            }
        }
        return new String();
    }
}