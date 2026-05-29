class Solution(object):
    def plusOne(self, digits):
        """
        :type digits: List[int]
        :rtype: List[int]
        """
        s="".join(map(lambda a:str(a),digits))
        k=str(int(s)+1)
        l=[]
        for i in range(len(k)):
            l.append(int(k[i]))
        return l
        