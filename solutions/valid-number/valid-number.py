class Solution:
    def isNumber(self, s: str) -> bool:
        # if(s.isdigit()):
        #     return True
        # else:
        #     return False
        if any(word in s.lower() for word in ("inf", "nan")):
            return False
        try:
            float(s)
            return True
        except ValueError:
            return False
        