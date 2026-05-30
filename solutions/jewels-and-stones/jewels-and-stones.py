class Solution:
    def numJewelsInStones(self, jewels: str, stones: str) -> int:
        self=0
        for i in jewels:
            if i in stones:
                self+=stones.count(i)
        return self