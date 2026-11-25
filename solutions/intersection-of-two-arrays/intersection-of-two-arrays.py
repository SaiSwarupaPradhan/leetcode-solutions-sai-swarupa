class Solution:
    def intersection(self, nums1: list[int], nums2: list[int]) -> list[int]:
        num1=set(nums1)
        num2=set(nums2)
        return list(num1.intersection(num2))
        