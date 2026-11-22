class Solution:
    def isPalindrome(self, s: str) -> bool:
        k=[i.lower() for i in s if(i.isalnum())]
        print(k)
        p="".join(k)
        print(p)
        if(p==p[::-1]):
            return True
        else:
            return False