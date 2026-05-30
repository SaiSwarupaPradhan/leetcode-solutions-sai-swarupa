class Solution:
    def lengthOfLastWord(self, s: str) -> int:
        k=(s.rstrip()).split()
        return len(k[-1])

        
        
        