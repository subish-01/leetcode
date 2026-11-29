class Solution 
{
    public int[] nextGreaterElement(int[] nums1, int[] nums2) 
    {
        HashMap<Integer,Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        int[] greater = new int[nums2.length];
        int[] res = new int[nums1.length];
        for(int i = nums2.length - 1 ; i >= 0; i--)
        {
            map.put(nums2[i],i);
            while(!stack.isEmpty() && stack.peek() <= nums2[i])
            {
                stack.pop();
            }
            if(!stack.isEmpty())
            {
                greater[i] = stack.peek();
            }
            else
            {
                greater[i] = -1;
            }
            stack.push(nums2[i]);
        }
        for(int i = 0; i < nums1.length; i++)
        {
            int index = map.get(nums1[i]);
            res[i] = greater[index];
        }
        return res;
    }
}