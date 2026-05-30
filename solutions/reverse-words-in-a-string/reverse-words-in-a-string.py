class Solution:
    def reverseWords(self, s: str) -> str:
        l=(s.strip()).split()
        k=[]
        for i in range(len(l)):
            m=l.pop()
            k.append(m)
        m=" ".join(k)
        return m
        
        