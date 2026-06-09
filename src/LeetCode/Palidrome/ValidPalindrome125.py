class Solution:
    def isPalindrome(self, s: str) -> bool:
        # Convert to lowercase and remove non-alphanumeric characters
        # ''.join(...)
        # join() 是一個字串方法，用於將一個可迭代對象（例如列表或生成器）中的元素連接成一個字串。
        # 在這裡，它將所有通過檢查並轉換為小寫的字符連接成一個新的字串。
        s = ''.join(c.lower() for c in s if c.isalnum())

        l = 0
        r = len(s)-1

        while l < r:
            if s[l] != s[r]:
                return False
            l += 1
            r -= 1
        return True