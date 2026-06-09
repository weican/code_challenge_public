class Solution:
    def longestPalindrome(self, s: str) -> int:
        counter = Counter(s)
        odd = 0
        l = 0

        for c in counter.values():
            if c % 2 == 0:
                l += c
            else:
                l += c -1
                odd = 1

        if odd == 1:
            l += 1

        return l