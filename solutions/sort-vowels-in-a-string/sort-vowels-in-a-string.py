class Solution:
    def sortVowels(self, s: str) -> str:
        j="AEIOUaeiou"
        l_vowel=[i for i in s if i in j]
        l_vowel.sort()
        l=list(s)
        k=0
        for i in range(len(l)):
            if l[i] in j:
                l[i]=l_vowel[k]
                k+=1
        return "".join(l)

          

        

        
                

        


        