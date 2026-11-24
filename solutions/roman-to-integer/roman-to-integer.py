class Solution:
    def romanToInt(self, s: str) -> int:
        d={"M":1000,"CM":900,"D":500,"CD":400,"C":100,"XC":90,"L":50,"XL":40,"X":10,"IX":9,"V":5,"IV":4,"I":1}
        total=0
        prev=0
        for i in reversed(s):
            current=d[i]
            if(current<prev):
                total=total-current
            else:
                total=total+current
            prev=current
        return total


        