class Solution:
    def findMedianSortedArrays(self, nums1: list[int], nums2: list[int]) -> float:
        l=sorted(nums1+nums2)
        n=len(l)
        if(n%2==0):
            return ((l[n//2-1]+l[n//2])/2.0)
        return float(l[n//2])
        