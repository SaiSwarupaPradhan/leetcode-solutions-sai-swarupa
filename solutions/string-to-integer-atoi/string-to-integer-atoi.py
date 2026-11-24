class Solution:
    def myAtoi(self, s: str) -> int:
        INT_MIN=-(1<<31)
        INT_MAX=(1<<31)-1
        s=s.lstrip()
        if not s:
            return 0
        sign=1
        start=0
        if(s[0]=="-"):
            sign=-1
            start=1
        elif(s[0]=="+"):
            start=1
        result=0
        for i in range(start,len(s)):
            if(s[i].isdigit()):
                result=(result*10)+(ord(s[i])-ord("0"))
            else:
                break
        result=result*sign
        if(result<INT_MIN):
            return INT_MIN
        elif(result>INT_MAX):
            return INT_MAX;
        else:
            return result
        
        