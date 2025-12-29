import math
class Solution:
    def isPerfectSquare(self, num: int) -> bool:
        self=math.sqrt(num)
        if(self-int(self)==0):
            return True
        else:
            return False
        