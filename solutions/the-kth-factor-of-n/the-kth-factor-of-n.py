class Solution:
    def kthFactor(self, n: int, k: int) -> int:
        m=[]
        for i in range(1,n+1):
            if n%i==0:
                m.append(i)
        print(m)
        if len(m)>=k:
            return m[k-1]
        else:
            return -1

        