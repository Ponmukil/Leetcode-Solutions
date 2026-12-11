class Solution:
    def canJump(self, nums: list[int]) -> bool:
        g=len(nums)-1
        for i in range(g-1,-1,-1):
            if(i+nums[i]>=g):
                g=i
        if(g==0):
            return True
        else:
            return False