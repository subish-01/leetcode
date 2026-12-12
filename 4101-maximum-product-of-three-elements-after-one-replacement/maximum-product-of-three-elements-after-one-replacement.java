class Solution 
{
    public long maxProduct(int[] nums) 
    {
        int largest = Integer.MIN_VALUE,sec_largest = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++)
        {
            if(Math.abs(nums[i]) > largest)
            {
                sec_largest = largest;
                largest = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i]) > sec_largest && Math.abs(nums[i]) <= largest)
            {
                sec_largest = Math.abs(nums[i]);
            }
        }
        long product = (long)largest * (long)sec_largest * 100000;
        return product;
    }
}