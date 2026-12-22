class Solution 
{
    public int minDeletion(String s, int k) 
    {
        HashMap<Character,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(char ch : s.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }
        for(char ch : map.keySet())
        {
            list.add(map.get(ch));
        }
        int diff = map.size() - k;
        if(diff <= 0) return 0;
        Collections.sort(list);
        int count = 0;
        for(int i = 0; i < diff; i++)
        {
            count += list.get(i);
        }
        return count;
    }
}