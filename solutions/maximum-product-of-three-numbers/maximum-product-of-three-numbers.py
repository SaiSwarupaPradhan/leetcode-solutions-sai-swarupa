class Solution:
    def maximumProduct(self, nums: List[int]) -> int:
        nums.sort(reverse=True)
        product=nums[0]*nums[1]*nums[2]
        p=nums[0]*nums[-1]*nums[-2]
        if(product>p):
            print(product)
            return product
        else:
            print(p)
            return p
        

        