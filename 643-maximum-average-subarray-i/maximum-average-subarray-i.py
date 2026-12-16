class Solution:
    def findMaxAverage(self, nums: list[int], k: int) -> float:
        l=0
        cur_avg=float("-inf")
        max_avg=float("-inf")
        cur_sum=0
        if len(nums) == 1:
            return nums[0]
        for r in range(len(nums)):
            cur_sum+=nums[r]
            if (r-l+1) == k:
                cur_avg= cur_sum/k
                max_avg=max(max_avg,cur_avg)
                cur_sum-=nums[l]
                l+=1
            else:
                continue
        return max_avg