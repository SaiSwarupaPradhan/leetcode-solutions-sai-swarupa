class Solution:
    def isPowerOfFour(self, n: int) -> bool:
        if(n<0):
            return False
        else:
            if(((n&(n-1))==0) and (n&(0x55555555)!=0)):
                return True
            else:
                return False
        