class Solution 
{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int nums : bulbs)
        {
            map.put(nums,map.getOrDefault(nums,0) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for(int bulb : map.keySet())
        {
            if((map.get(bulb)&1) == 1)
            {
                list.add(bulb);
            }
        }
        Collections.sort(list);
        return list;
    }
}