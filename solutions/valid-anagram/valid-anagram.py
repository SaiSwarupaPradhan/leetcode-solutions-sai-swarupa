from collections import Counter
class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if(len(s)!=len(t)):
            return False
        ds=dict()
        dt=dict()
        for i in s:
            if i not in ds:
                ds[i]=s.count(i)
        for i in t:
            if i not in dt:
                dt[i]=t.count(i)
        return ds==dt
        # if(ds.keys()!=dt.keys()):
        #     return False
        # else:
        #     for key in ds:
        #         if(ds[key]!=dt[key]):
        #             return False
        # return True
        
        
        
        


        