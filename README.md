
### ===================== Common DATA structure =================
| 結構                  | 來源 / 類型                       | 常用場景                      | 範例 / 說明                                        |
| ------------------- | ----------------------------- | ------------------------- | ---------------------------------------------- |
| **Stack**           | `list` or `collections.deque` | 括號配對、單調棧、DFS              | `stack = []`, `stack.append(x)`, `stack.pop()` |
| **Deque**           | `collections.deque`           | 雙端佇列、滑動視窗（sliding window） | `dq = deque()`, `dq.appendleft()`, `dq.pop()`  |
| **Heap (Min-Heap)** | `heapq`                       | Top K 問題、Priority Queue   | `heappush()`, `heappop()`                      |
| **Heap (Max-Heap)** | `heapq + 負號`                  | 取最大值時使用                   | `heappush(h, -x)`，取出時 `-heappop(h)`            |
| **Set**             | `set`                         | 去重、快速查找                   | `s = set()`, `x in s`                          |
| **Dict / Map**      | `dict`                        | 快速 key-value 存取           | `d = {}`, `d[key] = value`                     |
| **defaultdict**     | `collections.defaultdict`     | 建圖、計數、群組                  | `d = defaultdict(list/int/set)`                |
| **Counter**         | `collections.Counter`         | 統計字元、元素頻率                 | `c = Counter("aabb")`, `c.most_common()`       |
| **String**          | `str`                         | 常用於字元題、hash 題             | 可切割、反轉、計數等                                     |
| **List**            | `list`                        | 多數題目基本結構                  | 切片、遍歷、排序等                                      |
| **Tuple**           | `tuple`                       | 作為 dict/set 的 key         | 不可變結構，常用於狀態表示                                  |
| **PriorityQueue**   | `queue.PriorityQueue`         | 有 thread-safety 的 heap    | 多線程場景用較多                                       |

### ====================== Two Pointers ======================

# Two Sum (Two Pointers)
````Python
def twoSum(numbers: List[int], target: int) -> List[int]:
    left, right = 0, len(numbers) - 1
    while left < right:
        total = numbers[left] + numbers[right]
        if total == target:
            return [left + 1, right + 1]  # 1-based indexing
        elif total < target:
            left += 1
        else:
            right -= 1
    return [-1, -1]  # Not found
````
# Remove Duplicates (Two Pointers)
````Python
def removeDuplicates(nums: List[int]) -> int:
    if not nums:
        return 0
    slow = 0
    for fast in range(1, len(nums)):
        if nums[fast] != nums[slow]:
            slow += 1
            nums[slow] = nums[fast]
    return slow + 1
````

### ====================== Tree Problems ======================
````Python
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right
````
# Tree Depth (Postorder Traversal)
````Python
def maxDepth(root: Optional[TreeNode]) -> int:
    if not root:
        return 0
    left = maxDepth(root.left)
    right = maxDepth(root.right)
    return max(left, right) + 1
````
# Count Nodes (DFS)
````Python
def countNodes(root: Optional[TreeNode]) -> int:
    if not root:
        return 0
    return countNodes(root.left) + countNodes(root.right) + 1
````
# BST 
````Python
def traverse(root):
    if not root:
        return
    traverse(root.left)
    # 中序遍历代码位置
    print(root.val)
    traverse(root.right)
````
### ====================== Graph Problems ======================

# Shortest Path (BFS)
````Python
def BFS(start: 'Node', target: 'Node') -> int:
    q = deque([start])
    visited = set([start])
    step = 0

    while q:
        size = len(q)
        for _ in range(size):
            cur = q.popleft()
            if cur == target:
                return step
            for neighbor in cur.adj():
                if neighbor not in visited:
                    q.append(neighbor)
                    visited.add(neighbor)
        step += 1
    return -1  # Target not reachable
````
### ====================== Backtracking ======================

# Backtracking (DFS with State)
````Python
def backtrack(root: TreeNode, track: List[int]):
    if not root:
        return
    for child in root.children:
        track.append(child.val)  # Make a choice
        backtrack(child, track)  # Recurse
        track.pop()  # Undo the choice
````

### ====================== Sliding Window ======================
# 固定大小的滑动窗口
## 用于解决窗口大小固定的问题，例如求长度为 k 的子数组的最大值。
````Python
def lengthOfLongestSubstring(s: str) -> int:
    from collections import defaultdict
    
    left = 0
    char_index = defaultdict(int)  # 存储字符最近出现的位置
    max_len = 0
    
    for right in range(len(s)):
        current_char = s[right]
        # 如果字符已经出现过且在窗口内，移动左指针
        if current_char in char_index and char_index[current_char] >= left:
            left = char_index[current_char] + 1
        # 更新字符位置
        char_index[current_char] = right
        # 更新最大长度
        max_len = max(max_len, right - left + 1)
    return max_len
````
##  Minimum Window Substring (Sliding Window)
````Python
from collections import defaultdict

def minWindow(s: str, t: str) -> str:
    # 统计 t 中每个字符的出现次数
    need = defaultdict(int)
    for c in t:
        need[c] += 1

    # 初始化滑动窗口的左右指针
    left, right = 0, 0
    # valid 表示窗口中满足 need 条件的字符个数
    valid = 0
    # 记录窗口中字符的出现次数
    window = defaultdict(int)
    # 记录最小覆盖子串的起始位置和长度
    start, min_len = 0, float('inf')

    # 开始滑动窗口
    while right < len(s):
        # 移动右指针，扩大窗口
        c = s[right]
        right += 1
        # 如果当前字符在 need 中，更新窗口中的字符计数
        if c in need:
            window[c] += 1
            # 如果窗口中该字符的数量达到 need 中的要求，valid + 1
            if window[c] == need[c]:
                valid += 1

        # 当窗口中所有字符都满足 need 条件时，尝试缩小窗口
        while valid == len(need):
            # 更新最小覆盖子串的起始位置和长度
            if right - left < min_len:
                start = left
                min_len = right - left
            # 移动左指针，缩小窗口
            d = s[left]
            left += 1
            # 如果移出的字符在 need 中，更新窗口中的字符计数
            if d in need:
                # 如果窗口中该字符的数量正好满足 need 中的要求，valid - 1
                if window[d] == need[d]:
                    valid -= 1
                window[d] -= 1

    # 如果找到最小覆盖子串，返回它；否则返回空字符串
    return "" if min_len == float('inf') else s[start:start + min_len]
````
### ====================== Binary Search ======================

# Binary Search
````Python
def binarySearch(nums: List[int], target: int) -> int:
    left, right = 0, len(nums) - 1
    while left <= right:
        mid = left + (right - left) // 2
        if nums[mid] == target:
            return mid
        elif nums[mid] < target:
            left = mid + 1
        else:
            right = mid - 1
    return -1
````
### ====================== Monotonic Stack ======================

# Next Greater Element (Monotonic Stack)
````Python
def nextGreaterElement(nums: List[int]) -> List[int]:
    n = len(nums)
    # 初始化结果数组，默认值为 -1
    res = [-1] * n
    # 单调栈，用于存储待处理的元素
    stack = []
    # 从右向左遍历数组
    for i in range(n - 1, -1, -1):
        # 如果栈顶元素小于等于当前元素，弹出栈顶元素
        while stack and stack[-1] <= nums[i]:
            stack.pop()
        # 如果栈不为空，栈顶元素就是当前元素的下一个更大元素
        res[i] = stack[-1] if stack else -1
        # 将当前元素压入栈中
        stack.append(nums[i])
    return res
````
### ====================== Trie ======================

# Trie Implementation
````Python
class TrieNode:
    def __init__(self):
        # 子节点字典，key 是字符，value 是对应的 TrieNode
        self.children = {}
        # 标记当前节点是否是一个单词的结尾
        self.is_word = False

class Trie:
    def __init__(self):
        # 初始化根节点
        self.root = TrieNode()

    def insert(self, word: str) -> None:
        # 从根节点开始
        node = self.root
        for c in word:
            # 如果字符不在子节点中，创建一个新的 TrieNode
            if c not in node.children:
                node.children[c] = TrieNode()
            # 移动到下一个节点
            node = node.children[c]
        # 标记当前节点是一个单词的结尾
        node.is_word = True

    def search(self, word: str) -> bool:
        # 从根节点开始
        node = self.root
        for c in word:
            # 如果字符不在子节点中，返回 False
            if c not in node.children:
                return False
            # 移动到下一个节点
            node = node.children[c]
        # 返回当前节点是否是一个单词的结尾
        return node.is_word

    def startsWith(self, prefix: str) -> bool:
        # 从根节点开始
        node = self.root
        for c in prefix:
            # 如果字符不在子节点中，返回 False
            if c not in node.children:
                return False
            # 移动到下一个节点
            node = node.children[c]
        # 只要前缀存在，返回 True
        return True
````
### ====================== Dynamic Programming ======================

# Minimum Path Sum (DP)
````Python
def minPathSum(grid: List[List[int]]) -> int:
    m, n = len(grid), len(grid[0])
    dp = [[0] * n for _ in range(m)]
    dp[0][0] = grid[0][0]

    # Fill first row
    for j in range(1, n):
        dp[0][j] = dp[0][j - 1] + grid[0][j]

    # Fill first column
    for i in range(1, m):
        dp[i][0] = dp[i - 1][0] + grid[i][0]

    # Fill rest of the grid
    for i in range(1, m):
        for j in range(1, n):
            dp[i][j] = min(dp[i - 1][j], dp[i][j - 1]) + grid[i][j]

    return dp[-1][-1]
````
### ====================== Priority Queue ======================

# Kth Largest Element (Heap)
````Python
def findKthLargest(nums: List[int], k: int) -> int:
    return heapq.nlargest(k, nums)[-1]
````
### ====================== Interval Problems ======================

# Merge Intervals
````Python
def merge(intervals: List[List[int]]) -> List[List[int]]:
    # 按区间的起点升序排序
    intervals.sort(key=lambda x: x[0])
    # 初始化合并后的区间列表
    merged = []
    for interval in intervals:
        # 如果 merged 为空，或者当前区间与 merged 中最后一个区间不重叠，直接添加
        if not merged or merged[-1][1] < interval[0]:
            merged.append(interval)
        else:
            # 否则，合并当前区间与 merged 中最后一个区间
            merged[-1][1] = max(merged[-1][1], interval[1])
    return merged
````

### ====================== Example DP Patterns ======================

# Distinct Ways (DP)
````Python
def numWays(target: int, ways: List[int]) -> int:
    # 初始化 dp 数组，dp[i] 表示达到目标值 i 的组合数
    dp = [0] * (target + 1)
    # 达到目标值 0 的组合数为 1（空组合）
    dp[0] = 1
    # 遍历目标值从 1 到 target
    for i in range(1, target + 1):
        # 遍历所有可能的组合方式
        for way in ways:
            # 如果当前组合方式小于等于目标值，更新 dp[i]
            if way <= i:
                dp[i] += dp[i - way]
    # 返回达到目标值 target 的组合数
    return dp[target]
````
### ====================== Example Suffix Arry Patterns ======================
````Python
def buildSuffixArray(s: str) -> List[int]:
    """
    构建后缀数组。
    后缀数组是一个包含所有后缀起始索引的数组，按字典序排序。
    参数:
        s (str): 输入字符串。
    返回:
        List[int]: 后缀数组，包含排序后的后缀起始索引。
    """
    # 生成所有后缀及其起始索引
    suffixes = [(s[i:], i) for i in range(len(s))]
    # 按字典序排序后缀
    suffixes.sort()
    # 提取排序后的起始索引
    return [suffix[1] for suffix in suffixes]
````
### ====================== Useful Libraries ======================
````Python
s = "cat"
s.isalpha() # True
s = "123"
s.isdigit() # True  
s = "-123"
s.isdigit() # False due to - sign, try lstrip('+-')
s = "12A"
s.isalnum() # True
s = "123.456789"
f = float(s)
print(format(f,".3f")) # 123.456
x = 3.14159
print("{:.2f}".format(x))  # Output: 3.14
print(round(x, 2)) # 3.14
s = "hello"
reversed_s = s[::-1] # "olleh"
s = "hello"
reversed_s = ''.join(reversed(s)) # "olleh"
s = ['a','b','c']
s.reverse()
print(s)  # ['c', 'b', 'a']
````
# Sorting
````Python
nums = [3, 1, 4, 1, 5, 9]
nums.sort()  # Ascending
nums.sort(reverse=True)  # Descending
````
# String
````Python
# 去除前後空白（空格、\n、\t）
text = "   Hello World!  \n"
text.strip() # 'Hello World!'
# 去除特定字元（不是只限空白）
url = "https://example.com/"
url.strip('/') # 'https://example.com'
# strip() vs lstrip() vs rstrip()
s = "  hello world  "
print(s.strip())   # 'hello world'
print(s.lstrip())  # 'hello world  '
print(s.rstrip())  # '  hello world'
s.upper() # "abc".upper() → "ABC"
s.lower() #"ABC".lower() → "abc"
s.title() # "hello world".title() → "Hello World"
s.capitalize() # "hello".capitalize() → "Hello"
s.startswith(prefix) # "hello".startswith("he") → True
s.endswith(suffix)   # "hello".endswith("lo") → True
s.count(sub)   # "banana".count("a") → 3
s.isalpha()   # "abc".isalpha() → True
s.isdigit()
s.isalnum()   # "abc123".isalnum() → True
s.replace(old, new)	# "a-b-c".replace("-", "_") → "a_b_c"
````
# 使用正則表達式提取字詞（單詞）
````Python
text = "Hello, world! 123"
import re
words = re.findall(r'\b\w+\b', text)
print(words)  # ['Hello', 'world', '123']
# 找出所有符合條件的字串
re.findall(r'\d+', 'abc123def456')  # ['123', '456']
# 第一個符合的匹配（回傳 match object 或 None）
re.search(r'\d+', 'abc123def')      # '123'
# 只在開頭比對（從字串開頭檢查有沒有符合）
re.match(r'\d+', '123abc')   # ✅ 有 match
re.match(r'\d+', 'abc123')   # ❌ None
````
# enumerate() - 同時拿 index & value
````python
arr = ['a', 'b', 'c']
for idx, val in enumerate(arr):
    print(idx, val)

# ➜ 0 a
# ➜ 1 b
# ➜ 2 c
````
# Max and Min
````Python
max_val = max(nums)
min_val = min(nums)
words = ['hi', 'hello', 'a']
print(max(words, key=len))  # ➜ 'hello'
````
# map()
````python
a = [1,2,3]
map(str,a) # ['1','2','3']

def f(x):
    return x+1
map(f,a)  # [2,3,4]
````
# any() / all()
````python
nums = [0, 1, 2]
print(any(nums))  # ➜ True （至少一個為真）
print(all(nums))  # ➜ False （0 為假）
# 數字相加
n = 213
tmp  = 0
while n > 0:
    tmp += n % 10
    n //= 10

sum(map(int, str(tmp)))  # ➜ 6

# 把一串字元數字轉成真正的整數
num = 0
s = "123"
for c in s:
    num = num * 10 + int(c) # -> 123
# array 相加  all
nums = [1, 2, 3]
print(all(n > 0 for n in nums))  # ➜ True
````
# Binary Search
````Python
import bisect
nums = [1, 2, 3, 4, 5]
index = bisect.bisect_left(nums, 3)  # Find insertion point
````
# Priority Queue (Heap)
````Python
import heapq
nums = [3, 1, 4, 1, 5, 9]
heapq.heapify(nums)  # 将列表转换为堆 Min-heap by default
heapq.heappush(nums, 2)  # 添加元素
print(heapq.heappop(nums))  # 弹出最小元素

nums = [5, 1, 7, 3, 9]
print(heapq.nlargest(3, nums))   # ➜ [9, 7, 5]
print(heapq.nsmallest(2, nums))  # ➜ [1, 3]
````
# 将两个列表按索引配对
````Python
list1 = [1, 2, 3]
list2 = ['a', 'b', 'c']
zipped = zip(list1, list2)
# 转换为列表查看结果
print(list(zipped))  # 输出: [(1, 'a'), (2, 'b'), (3, 'c')]
````
# defaultdict: 带默认值的字典
````Python
from collections import defaultdict
d = defaultdict(int)
d['a'] += 1  # 不需要初始化
````
# Counter: 计数器，用于统计元素频率
````Python
from collections import Counter
cnt = Counter("banana apple banana orange apple apple")
print(cnt) # Counter({'a': 10, 'p': 6, 'n': 5, ' ': 5, 'e': 4, 'l': 3, 'b': 2, 'o': 1, 'r': 1, 'g': 1})
c = Counter("banana apple banana orange apple apple".split())
print(c)                 # Counter({'apple': 3, 'banana': 2, 'orange': 1})
print(c.most_common(2))  # [('apple', 3), ('banana', 2)] value 相同則亂數排序
# most_common會回傳出現次數最多的前 n 個詞，但有個潛在問題是：當出現次數一樣時，它不一定會根據字母順序排序。
top_n = sorted(count.items(), key=lambda x: (-x[1], x[0]))[:n] 
# 第一優先排序條件是 -x[1] → 詞頻高的排前面。x[1]取出詞頻, -x[1] 倒序, x[0]	單字本身，用來在詞頻相同時按字母排序
print(list(c.elements()))  # ['banana', 'banana', 'apple', 'apple', 'apple', 'orange']
c.items()	            #回傳 (元素, 次數) 組合	for k, v in c.items():
c.keys()                #所有元素	list(c.keys())
c.update(iterable or dict)	# 增加元素數量	c.update(['a', 'b'])
c.subtract(iterable or dict)	# 減少元素數量（會有負值）	c.subtract({'a': 1})
c.clear()	            # 清空計數器	c.clear()
dict(c)	                # 轉成一般字典	dict(c)
````
# deque: 双端队列，用于高效的队列和栈操作
````Python
from collections import deque
q = deque([1, 2, 3])
q.append(4)      # 右側添加
q.appendleft(0)  # 左侧添加
q.pop()          # 右侧移除
q.popleft()      # 左側移除
````

# 使用 cmp_to_key 进行排序
## cmp_function: 一个接受两个参数的函数，返回负数、零或正数，分别表示第一个参数小于、等于或大于第二个参数。
````Python
from functools import cmp_to_key

# 定义一个比较函数
def compare(a, b):
    if a < b:
        return -1  # a 排在 b 前面
    elif a > b:
        return 1   # a 排在 b 后面
    else:
        return 0   # a 和 b 相等

nums = [3, 1, 4, 1, 5, 9]
sorted_nums = sorted(nums, key=cmp_to_key(compare))
print(sorted_nums)  # 输出: [1, 1, 3, 4, 5, 9]
````
# 初始化最大值和最小值
````Python
maxTmp = float('-inf')  # 负无穷，确保任何值都比它大
minTmp = float('inf')   # 正无穷，确保任何值都比它小

# 遍历数组，更新最大值和最小值
nums = [3, 1, 4, 1, 5, 9, 2, 6, 5, 3]
for num in nums:
    if num > maxTmp:
        maxTmp = num  # 更新最大值
    if num < minTmp:
        minTmp = num  # 更新最小值

print("最大值:", maxTmp)  # 输出: 9
print("最小值:", minTmp)  # 输出: 1
````
# itertools.permutations & combinations 範例
````Python
from itertools import permutations, combinations

# permutations: 所有排列（順序有差）
for p in permutations([1, 2, 3]):
    print(p)
#(1, 2, 3)
#(1, 3, 2)
#(2, 1, 3)
#(2, 3, 1)
#(3, 1, 2)
#(3, 2, 1)

# permutations with r=2：長度為 2 的排列
for p in permutations([1, 2, 3], 2):
    print(p)

#(1, 2)
#(1, 3)
#(2, 1)
#(2, 3)
#(3, 1)
#(3, 2)
````
````Python
# k 做遍歷array, k 有可能 > nums
n = len(nums)
k %= n
````

# 求質數
````python
def is_prime(num):
    if num <= 1:
        return False
    for i in range(2, int(math.sqrt(num)) + 1):
        if num % i == 0:
            return False
    return True
````
# 亂數
````python
import random
# Return a random element
random.randint(0, 10)
nums = [1,2,3,4,5]
def suffle(nums):
    return random.sample(nums, len(nums))

nums = [1,2,3,4,5]
words = ["apple", "Coin", "Banana", "dcar"]
assert len(suffle(nums)) == len(nums), "Failed to suffle, Outpput doesn't match"

def test_suffle(nums, runs):
    positionCnt = defaultdict(lambda: defaultdict(int))
    
    for _ in range(runs):
        suffled = suffle(nums)
        for i, item in enumerate(suffled):
            positionCnt[i][item] +=1
            
    normalPosition = {char:dict(pos) for char, pos in positionCnt.items()}
    print(json.dumps(normalPosition, indent=2))
test_suffle(words, 100)
````
# prefix
````python
size = max(len(s1), len(s2))
cnt = 0
for i in range(size):
    if s1[i] == s2[i]:
        cnt += 1
````
