class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False
        chars = [0] * 128

        for c in s:
            chars[ord(c)] += 1

        for c in t:
            chars[ord(c)] -=1
            if chars[ord(c)] < 0:
                return False
        return True
    