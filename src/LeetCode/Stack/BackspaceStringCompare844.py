class Solution:
    def backspaceCompare(self, s: str, t: str) -> bool:
        sStack = []
        tStack = []

        for c in s:
            if c == "#":
                if sStack:
                    sStack.pop()
            else:
                sStack.append(c)

        for c in t:
            if c == "#":
                if tStack:
                    tStack.pop()
            else:
                tStack.append(c)

        sRes = ''.join(c for c in sStack)
        tRes = ''.join(c for c in tStack)

        return sRes == tRes
        