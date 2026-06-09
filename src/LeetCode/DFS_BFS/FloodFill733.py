class Solution:
    def floodFill(self, image: List[List[int]], sr: int, sc: int, color: int) -> List[List[int]]:
        def helper(image, sr,sc, color):

            if sr > len(image)  -1 or sr < 0:
                return image
            if sc > len(image[0]) -1 or sc < 0:
                return image

            if image[sr][sc] == oldColor: # 1 != 2
                image[sr][sc] = color
                helper(image, sr-1, sc, color)
                helper(image, sr, sc+1, color)
                helper(image, sr+1, sc, color)
                helper(image, sr, sc-1, color)

            return image
        oldColor =  image[sr][sc] 
        if image[sr][sc] != color:
            helper(image, sr, sc, color)
        return image