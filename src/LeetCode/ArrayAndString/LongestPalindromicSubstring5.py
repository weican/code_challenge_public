class Solution:
    def longestPalindrome(self, s: str) -> str:
        if not s:
            return ""
        
        start = e = 0
        
        def helper(l, r):
            while l >= 0 and r < len(s) and s[l] == s[r]:
                l -=1
                r += 1
            return l + 1, r - 1
        
        for i in range(len(s)):

            l1, r1 = helper(i,i)
            l2, r2 = helper(i,i+1)
            
            if r1 - l1 > e - start:
                start, e = l1,r1
            if r2 - l2 > e - start:
                start, e = l2,r2
                
        return s[start:e+1]
        