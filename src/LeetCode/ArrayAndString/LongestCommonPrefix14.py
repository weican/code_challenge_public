import __main__
from typing import List

class Solution:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        if not strs:
            return ""

        # 以第一個字符串為基準
        base = strs[0]

        for i in range(len(base)):
            # 遍歷其他字符串
            for s in strs[1:]:
                # 如果當前字符不匹配或字符串長度不足
                if i >= len(s) or s[i] != base[i]:
                    return base[:i]  # 返回當前的最長公共前綴

        # 如果全部匹配，返回第一個字符串
        return base
    

if __name__ == "__main__":
    s = Solution()
    res = s.longestCommonPrefix(["flower","flow","flight","flokk"])
    print(res)
    