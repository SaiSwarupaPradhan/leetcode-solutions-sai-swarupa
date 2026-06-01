class Solution:
    def findNumbers(self, nums: List[int]) -> int:
        nums=[int(i) for i in nums if (len(str(i))%2)==0]
        return len(nums)
        