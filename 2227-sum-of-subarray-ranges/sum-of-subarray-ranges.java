class Solution 
{
    public long subArrayRanges(int[] nums) 
    {
        long score = 0;
        for(int i = 0; i < nums.length; i++)
        {
            int min = nums[i];
            int max = nums[i];
            for(int j = i + 1; j < nums.length; j++)
            {
                if(nums[j] > max)
                {
                    max = nums[j];
                }
                else if(nums[j] < min)
                {
                    min = nums[j];
                }
                score += max - min;
            }
        }
        return score;
    }
}