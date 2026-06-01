class Solution:
    def sumOfTheDigitsOfHarshadNumber(self, x: int) -> int:
        sum=0
        temp=x
        while(x!=0):
            rem=x%10
            sum+=rem
            x=int(x/10)
        if(temp%sum==0):
            return sum
        else:
            return -1
        