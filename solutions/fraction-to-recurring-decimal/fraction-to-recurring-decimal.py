class Solution:
    def fractionToDecimal(self, numerator: int, denominator: int) -> str:
        if(numerator==0):
            return str(0)
        parts: list[str]=[]
        if (numerator<0)^(denominator<0):
            parts.append("-")
        num,den=abs(numerator),abs(denominator)
        q,rem=divmod(num,den)
        parts.append(str(q))
        if rem==0:
            return "".join(parts)
        parts.append(".")
        remainder_index: dict[int,int]={}
        while(rem!=0):
            if rem in remainder_index:
                idx=remainder_index[rem]
                parts.insert(idx,"(")
                parts.append(")")
                break
            remainder_index[rem]=len(parts)
            q,rem=divmod(rem*10,den)
            parts.append(str(q))
        return "".join(parts)        