class Solution:
    def subtractProductAndSum(self, n: int) -> int:
        prod=1
        sum=0
        while(n!=0):
            rem=n%10
            # print(rem)
            prod*=rem
            sum+=rem
            n=int(n/10)
        # print(prod)
        # print(sum)
        return (prod-sum)
        