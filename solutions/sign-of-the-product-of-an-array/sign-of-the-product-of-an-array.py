class Solution:
    def arraySign(self, nums: List[int]) -> int:
        prod=1
        for i in nums:
            if(i<0):
                prod=prod*-1
            if(i==0):
                prod=0
        return prod
        