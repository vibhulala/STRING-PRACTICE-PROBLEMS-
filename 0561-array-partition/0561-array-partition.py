class Solution:
    def arrayPairSum(self, nums: List[int]) -> int:
        nums.sort()
        total=0
        for i in range (0,len(nums),2):#(start,stop,step)
            total+=nums[i]
        return total