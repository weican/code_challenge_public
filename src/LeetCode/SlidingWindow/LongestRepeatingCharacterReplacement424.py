    
class Solution:
    
    def characterReplacement(self, s: str, k: int) -> int:
        left = 0
        max_count = 0  # Max frequency of any single character in the current window
        char_count = defaultdict(int)  # Dictionary to track character frequencies
        max_length = 0

        for right in range(len(s)):
            char_count[s[right]] += 1
            max_count = max(max_count, char_count[s[right]])
            print(char_count)
            
            # If window size - most frequent char count > k, shrink window
            while (right - left + 1) - max_count > k:
                char_count[s[left]] -= 1
                left += 1  # Shrink the window from the left

            # Update max_length to track the longest valid substring
            max_length = max(max_length, right - left + 1)

        return max_length
    
    
# 使用**滑动窗口（Sliding Window）**的方法，我们可以：

# 用 left 和 right 指针表示窗口范围，窗口表示当前正在考虑的子串。
# 维护窗口内字符的频率，并记录窗口内出现最多的某个字符次数 (max_count)。
# 计算窗口中需要替换的字符数：
# 窗口大小 - 窗口内最多字符的数量 = 需要替换的字符数。
# 如果需要替换的字符数 <= k，说明这个窗口是合法的，我们扩大窗口。
# 如果需要替换的字符数 > k，说明超出了 k 的限制，我们缩小窗口 (left 右移)。
    
    
    