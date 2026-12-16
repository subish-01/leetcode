class Solution 
{
    public int longestSubarray(int[] nums) 
    {
        int left = 0;
        int zero_count = 0;
        int res = 0;
        for(int right = 0; right < nums.length; right++)
        {
            if(nums[right] == 0)
            {
                zero_count++;
            }
            while(zero_count > 1)
            {
                if(nums[left] == 0)
                {
                    zero_count--;
                }
                left++;
            }
            res = Math.max(res,right - left + 1);
        }
        return res - 1;
    }
}