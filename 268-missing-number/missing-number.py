class Solution:
    def missingNumber(self, nums: list[int]) -> int:
        length = len(nums)
        sum = 0
        total_sum = (length * (length + 1))//2
        for i in range(0,length):
            sum += nums[i]
        return total_sum - sum