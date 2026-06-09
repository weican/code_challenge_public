
from typing import List


class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        map = {}

        for s in strs:
            key = ''.join(sorted(s))

            if key not in map:
                map[key] = []

            # map[key].append(s)
            map[key] = s

        return list(map.values())

if __name__ == "__main__":
    s = Solution()
    res = s.groupAnagrams(["eat","tea","tan","ate","nat","bat"])
    print(res)