class Solution:
    def addDigits(self, num: int) -> int:
        if(num<10):
            return num
        while(num>9):
            l=[int(i) for i in str(num)]
            t=sum(l)
            if t<=9:
                return t
            else:
                num=t


        