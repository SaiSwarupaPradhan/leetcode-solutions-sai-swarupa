import sys
sys.set_int_max_str_digits(100000)
class Solution:
    def addToArrayForm(self, num: List[int], k: int) -> List[int]:
        self='0'
        for i in range(len(num)):
            self=self+str(num[i])
        l=str(int(self)+k)
        num=[]
        for i in range(len(l)):
            num.append(int(l[i]))
        return num      
    
        
        



        
        