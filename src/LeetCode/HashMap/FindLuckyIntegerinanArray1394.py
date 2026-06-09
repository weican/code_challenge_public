class Solution:
    def findLucky(self, arr: List[int]) -> int:
        dict = {}
        maxKey = -1

        for i in arr:
            if i in dict:
                dict[i] += 1
            else:
                dict[i] = 1


        for index, value in dict.items():
            if index == value:
                if value > maxKey:
                    maxKey = value

        return maxKey