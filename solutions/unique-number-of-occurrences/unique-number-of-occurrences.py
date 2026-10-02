class Solution:
    def uniqueOccurrences(self, l: list[int]) -> bool:
        d={}
        s=set()
        for i in l:
            if i not in d.keys():
                d[i]=1
            else:
                d[i]+=1
        for i in d.values():
            try:
                s.add(i)
            except:
                return False
        if(len(d.values())==len(s)):
            return True
        else:
            return False
            
            
        
        
        
        