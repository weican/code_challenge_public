## Leetcode questions
### 以下根據問題而提出的可能的解法，很有可能會搭配使用不同的解法

#### 2pointers, Stack, Queue, Hash, Sort, Monotonic Queue, Monotonic Stack
#### BFS/DFS, Binary search, Backtracking , 暴力解, DP, Greedy, Trie
#### 加速: Memo


* 求Tree的深度 or sum of same level or graph
    * Postorder
  ````java
    // 定义：输入根节点，返回这棵二叉树的最大深度
    int maxDepth(TreeNode root) {
    if (root == null) {
    return 0;
    }
    // 利用定义，计算左右子树的最大深度
    int leftMax = maxDepth(root.left);
    int rightMax = maxDepth(root.right);
    // 整棵树的最大深度等于左右子树的最大深度取最大值，
    // 然后再加上根节点自己
    int res = Math.max(leftMax, rightMax) + 1;
    
        return res;
    }
  ````
* 找最短路徑
    * BFS
    ```java
    // 计算从起点 start 到终点 target 的最近距离
   int BFS(Node start, Node target) {
       Queue<Node> q; // 核心数据结构
       Set<Node> visited; // 避免走回头路

       q.offer(start); // 将起点加入队列
       visited.add(start);
       int step = 0; // 记录扩散的步数

       while (q not empty) {
           int sz = q.size();
           /* 将当前队列中的所有节点向四周扩散 */
           for (int i = 0; i < sz; i++) {
               Node cur = q.poll();
               /* 划重点：这里判断是否到达终点 */
               if (cur is target)
                   return step;
               /* 将 cur 的相邻节点加入队列 */
               for (Node x : cur.adj()) {
                   if (x not in visited) {
                       q.offer(x);
                       visited.add(x);
                   }
               }
           }
           /* 划重点：更新步数在这里 */
           step++;
       }
   }
    ```

* 求組合, all permutations/subsets (暴力解)
    * DFS
   ```Java
   int countNodes2(TreeNode root) {
           if(root == null) return 0;
           return countNodes2(root.left) + countNodes2(root.right) + 1;
   }
   ```
    * Backtracking
   ```java
   LinkedList<Integer> track = new LinkedList<>();
   // 回溯算法，关注点在树枝
   void backtrack(TreeNode root) {
       if (root == null) return;
       for (TreeNode child : root.children) {
           // 做选择
           track.add(XXXX);
           printf("从 %s 到 %s", root, child);
           backtrack(child);
           // 撤销选择
           track.removeLast();
           printf("从 %s 到 %s", child, root);
       }
   }
   ```

* 求最佳解或最佳路徑, 通常前一個解會被現在的解使用, asked for maximum/minumum subarray/subset/options
    * DP
    * Greedy

  * Linked list 問題
      * 2 pointer slow and faster
    ```java
    public int[] twoSum(int[] numbers, int target) {
          // 一左一右两个指针相向而行
          int left = 0, right = numbers.length-1;

          while(left < right) {
              int sum = numbers[left] + numbers[right];
              if(sum == target) {
                  // 题目要求的索引是从 1 开始的
                  return new int[]{left + 1, right + 1};
              }else if(sum < target) {
                  left++; // 让 sum 大一点
              } else {
                  right--; // 让 sum 小一点
              }

          }
          return new int[] {-1,-1};
      }
    ```
    ```java
    int removeDuplicates(int[] nums) {
      if (nums.length == 0) {
          return 0;
      }
      int slow = 0, fast = 0;
      while (fast < nums.length) {
          if (nums[fast] != nums[slow]) {
              slow++;
              // 维护 nums[0..slow] 无重复
              nums[slow] = nums[fast];
          }
          fast++;
      }
      // 数组长度为索引 + 1
      return slow + 1;
    }
    ```
    ```java
    public int[] sortArrayByParityII(int[] nums) {
          int slow = 0;
          int fast = 1;
          int len = nums.length;

          while(slow < len && fast < len) {
              while(slow < len && nums[slow] % 2== 0) {
                  slow +=2;
              }
              while(fast < len && nums[fast] % 2 == 1) {
                  fast +=2;
              }

              if(slow < len && fast < len) {
                  swap(nums, slow, fast);
              }
          }
          return nums;
    }
    ```
      * Binary search

    * Sliding window
        * 左右指針 + hashmap
      ```java
      public String minWindow(String s, String t) {
        // 用于记录需要的字符和窗口中的字符及其出现的次数
        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();
        // 统计 t 中各字符出现次数
        for (char c : t.toCharArray()) 
            need.put(c, need.getOrDefault(c, 0) + 1);

        int left = 0, right = 0;
        int valid = 0; // 窗口中满足需要的字符个数
        // 记录最小覆盖子串的起始索引及长度
        int start = 0, len = Integer.MAX_VALUE;
        while (right < s.length()) {
            // c 是将移入窗口的字符
            char c = s.charAt(right);
            // 扩大窗口
            right++;
            // 进行窗口内数据的一系列更新
            if (need.containsKey(c)) {
                window.put(c, window.getOrDefault(c, 0) + 1);
                if (window.get(c).equals(need.get(c)))
                    valid++; // 只有当 window[c] 和 need[c] 对应的出现次数一致时，才能满足条件，valid 才能 +1
            }

            // 判断左侧窗口是否要收缩
            while (valid == need.size()) {
                // 更新最小覆盖子串
                if (right - left < len) {
                    start = left;
                    len = right - left;
                }
                // d 是将移出窗口的字符
                char d = s.charAt(left);
                // 缩小窗口
                left++;
                // 进行窗口内数据的一系列更新
                if (need.containsKey(d)) {
                    if (window.get(d).equals(need.get(d)))
                        valid--; // 只有当 window[d] 内的出现次数和 need[d] 相等时，才能 -1
                    window.put(d, window.get(d) - 1);
                }
            }
        }

        // 返回最小覆盖子串
        return len == Integer.MAX_VALUE ?
            "" : s.substring(start, start + len);
      }
      ```
* Interval and meeting room
   * 先排序，大到小 or 小到大 or 起点升序排列，起点相同时降序排列
   ```java
   LinkedList<int[]> res = new LinkedList<>();
   Arrays.sort(x, (a,b)-> { return a[0] - b[0]}) // 小到大
   // if(...)
   return res.toArray(new int[0][0]);
   ```
* Array 問題 or 求某個unique value
    * Hash

* 已經sort array 或提示O(n) 以下, 找出value
    * Binary search
   ```java
   int binarySearch(int[] nums, int target) {
       int left = 0; 
       int right = nums.length - 1; // 注意

       while(left <= right) {
           int mid = left + (right - left) / 2;
           if(nums[mid] == target)
               return mid; 
           else if (nums[mid] < target)
               left = mid + 1; // 注意
           else if (nums[mid] > target)
               right = mid - 1; // 注意
       }
       return -1;
   }
   ```
    * 2 pointer

* Palindromic
    * Expand Around Center
    * DP
    * 2 pointer

* Parentheses or recursion is banned
    * Stack

* in-place in Array
    * 2 pointer:  leetcode 75
    * sort

* Ask for common strings then
   * Hash Map
   * Trie

* Ask Top K element, Kth Largest
   * Priority Queue
    
* Ask stream questions medium 中位數
   * 2 Priority Queue
   ```java
    public MedianFinder() {
        large = new PriorityQueue<>();
        small = new PriorityQueue<>((a,b) -> {
            return b - a;
        });
    }
    
    public void addNum(int num) {
        if(small.size() > large.size()) {
            small.offer(num);
            large.offer(small.poll());
        } else  {
            large.offer(num);
            small.offer(large.poll());
        }
    }
    
    public double findMedian() {
        // 如果元素不一样多，多的那个堆的堆顶元素就是中位数
        if(large.size() < small.size()) {
            return small.peek();
        } else  if(large.size() > small.size()) {
            return large.peek();
        }
        // 如果元素一样多，两个堆堆顶元素的平均数是中位数
        return  (small.peek() + large.peek()) / 2.0;

    }
   ```

* Ask Next Greater or less Element questions
   * Monotonic Stack
   ``` java
   int[] res = new int[n];
   Stack<Integer> s = new Stack<>();
   // 倒着往栈里放
   for(int i = n -1; i >= 0; i--) {
      // 判定个子高矮
      while(!s.isEmpty() && s.peek() <= nums[i]) {
        // 矮个起开，反正也被挡着了。。。
        s.pop();
      }
      // nums[i] 身后的下一个更大元素
      res[i] = s.isEmpty()? -1: s.peek();
      s.push(nums[i]);
   }
   ```
* MonotonicQueue 新的队列结构，既能够维护队列元素「先进先出」的时间顺序，又能够正确维护队列中所有元素的最值，这就是「单调队列」结构。
   ```java
   class MonotonicQueue {
        // 双链表，支持头部和尾部增删元素
        // 维护其中的元素自尾部到头部单调递增
        LinkedList<Integer> q = new LinkedList<>();
        public void push(int n) {
            // 将小于 n 的元素全部删除
            while (!q.isEmpty() && q.getLast() < n) {
                q.pollLast();
            }
            // 然后将 n 加入尾部
            q.addLast(n);
        }
        public int max() {
            return q.getFirst();
        }
        public void pop(int n) {
            // 判断 data.getFirst() == n，
            // 是因为我们想删除的队头元素 n 可能已经被「压扁」了，可能已经不存在了
            if(n == q.getFirst()) {
                q.pollFirst();
            }
        }
    }
   ```
* Ask to efficiently store and retrieve keys in a dataset of strings
   * Trie
   ``` java
   class TrieNode {
      public boolean isWord;
      public TrieNode[] child = new TrieNode[26];
      public  TrieNode() {}
   }
   public class ImplementTrie208 {
       TrieNode root;
       public ImplementTrie208() {
           root = new TrieNode();
       }
       public void insert(String word) {
           TrieNode ws = root;
           for(int i = 0; i < word.length(); i++) {
               char c = word.charAt(i);
               if(ws.child[c - 'a'] == null) {
                   ws.child[c - 'a'] = new TrieNode();
               }
               ws = ws.child[c-'a']; // next child
           }
           ws.isWord = true;
       }
       public boolean search(String word) {
           TrieNode ws = root;
           for(int i = 0; i < word.length(); i++) {
               char c = word.charAt(i);
               if(ws.child[c-'a'] == null) return false;
               ws  = ws.child[c-'a'];
           }
           return ws.isWord;
       }
       public boolean startsWith(String prefix) {
           TrieNode ws = root;
           for(int i = 0; i < prefix.length(); i++) {
               char c = prefix.charAt(i);
               if(ws.child[c - 'a'] == null) return false;
               ws = ws.child[c-'a'];
           }
           return true;
       }
   }
   ```
### Useful Lib
```java
    // ArrayList Sort
    List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5, 3);
    Collections.sort(numbers);
    // Array sort 大到小
    Collections.sort(numbers, Collections.reverseOrder());
    
    // 反轉Array items
    List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5, 3);
    Collections.reverse(numbers);
    
    //打亂
    List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5, 3);
    Collections.shuffle(numbers);
    
    //找max or min
    List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5, 3);
    int max = Collections.max(numbers);
    int min = Collections.min(numbers);
    
    // Binary Search ArrayList
    Collections.binarySearch(numbers, 3);
    
    // quick sort  O(nlogn)  O(1) space
    // int[] nums = new int[3];
    Arrays.sort(nums);            
    Arrays.fill(row, 0);
    Arrays.binarySearch(nums, 3);
    Arrays.ToString(int[]);   // print 1d array
    Arrays.deepToString(int[][]); // print 2d array
    // copy 前3個
    Arrays.copyOf(numbers, 3);
    // 2 array value相等
    Arrays.equals(a, b);
    
    Math.max(n1,n2);
    Math.min(n1,n2);

    // 限制queue size
    Queue<Integer> queue = new ArrayBlockingQueue<>(10);
    int maxCapacity = ((ArrayBlockingQueue) queue).remainingCapacity();
    System.out.println("Maximum capacity of the queue: " + maxCapacity);

    // 给 nums2 降序排序
    PriorityQueue<int[]> maxPq = new PriorityQueue<>(
      (int[] p1, int[] p2) -> {
         return p2[1] - p1[1];
    }    // offer is O(nlogn)
    PriorityQueue.offer(x); // offer is O(nlogn)
    // priorityQueue 降序排序     
    Queue<Integer> priorityQueue = new PriorityQueue<>(Collections.reverseOrder());

    // hash map + sort  O(log(n))
    // Key Ascending
    TreeMap.put(key, value);
    TreeMap.getOrDefault(key, default value);
      i.e. TreeMap.put(key, TreeMap.getOrDefault(key, 0) + 1); //value++
    TreeMap.remove(key);
    TreeMap.replace(key, value);
    TreeMap.pollLastEntry();
    TreeMap.entrySet();
    // Get the first key greater than key
    TreeMap.higherKey(key);  
    TreeMap.lowerKey(key);
    
    //使用 tailMap 方法获取大于等于 3 的键值对组成的子映射
    //取key > 3 的所有kyes
    SortedMap<Integer, String> tailMap = map.tailMap(3);
    
    //TreeMap sorted by value Descending 降序, 先放到hashmap,避免null 在treemap 比較  
    HashMap<String, Integer> map = new HashMap<>();
    TreeMap<String, Integer> treeMap = new TreeMap<>((x1, x2) -> {
        return map.get(x2) - map.get(x1);
    });
    treeMap.putAll(map);
     
    // TreeMap key 降序 Descending
    Map<String, Integer> descendingMap = treeMap.descendingMap();
    // Print the descending TreeMap
    for (Map.Entry<String, Integer> entry : descendingMap.entrySet()) {
       System.out.println(entry.getKey() + " : " + entry.getValue());
    }
    // Or TreeMap key 降序 Descending
    Map<String, Integer> sortedMapDesc = new TreeMap<>(Collections.reverseOrder());
                
    // Print the keys and values of the map using entrySet()           
    Map<String, Integer> map = new HashMap<>();
       map.entrySet().forEach(x -> {
        System.out.println(x.getKey() + " = " + x.getValue());
    });
     // or
    for (Map.Entry<String, Integer> entry : map.entrySet()) {
        System.out.println(entry.getKey() + " = " + entry.getValue());
    }
     
    //最大公約數
    int gcd(int a, int b) {
      return b > 0? gcd(b,a%b) : a;
    }
    // ArrayList to String[]
    list.toArray(new String[0]);
    // ArrayList to int[]
    res.stream().mapToInt(Integer::intValue).toArray();    
    // Stirng to char[]
    char[] sArray = s.toCharArray();
    // Char[] to String
    String s = new String(sArray);
    // is Char?
    Character.isLetter(sArray[r]);
    // is Digit
    Character.isDigit(c);
    // get char from String
    s.charAt(i);
```

###  Example code
#### DP
##### Minimum (Maximum) Path to Reach a Target
Choose minimum (maximum) path among all possible paths before the current state, then add value for the current state.
```java
routes[i] = min(routes[i-1], routes[i-2], ... , routes[i-k]) + cost[i]
```
```java
for (int i = 1; i <= target; ++i) {
   for (int j = 0; j < ways.size(); ++j) {
       if (ways[j] <= i) {
           dp[i] = min(dp[i], dp[i - ways[j]] + cost / path / sum) ;
       }
   }
}
 
return dp[target]
```
##### Distinct Ways
Sum all possible ways to reach the current state.
```java
routes[i] = routes[i-1] + routes[i-2], ... , + routes[i-k]
```
Generate sum for all values in the target and return the value for the target.
```java
for (int i = 1; i <= target; ++i) {
   for (int j = 0; j < ways.size(); ++j) {
       if (ways[j] <= i) {
           dp[i] += dp[i - ways[j]];
       }
   }
}
return dp[target]
```
##### Merging Intervals
Find all optimal solutions for every interval and return the best possible answer.
```java
// from i to j
dp[i][j] = dp[i][k] + result[k] + dp[k+1][j]
```
Get the best from the left and right sides and add a solution for the current position.
```java
for(int l = 1; l<n; l++) {
   for(int i = 0; i<n-l; i++) {
       int j = i+l;
       for(int k = i; k<j; k++) {
           dp[i][j] = max(dp[i][j], dp[i][k] + result[k] + dp[k+1][j]);
       }
   }
}
 
return dp[0][n-1];
```

##### DP on Strings
Given two strings s1 and s2, return some result.
```java
//Most of the problems on this pattern requires a solution that can be accepted in O(n^2) complexity.

// i - indexing string s1
// j - indexing string s2
for (int i = 1; i <= n; ++i) {
   for (int j = 1; j <= m; ++j) {
       if (s1[i-1] == s2[j-1]) {
           dp[i][j] = /*code*/;
       } else {
           dp[i][j] = /*code*/;
       }
   }
}
```
##### Decision Making
Given a set of values find an answer with an option to choose or ignore the current value.
If you decide to choose the current value use the previous result where the value was ignored; vice-versa, if you decide to ignore the current value use previous result where value was used.
```java
// i - indexing a set of values
// j - options to ignore j values
for (int i = 1; i < n; ++i) {
   for (int j = 1; j <= k; ++j) {
       dp[i][j] = max({dp[i][j], dp[i-1][j] + arr[i], dp[i-1][j-1]});
       dp[i][j-1] = max({dp[i][j-1], dp[i-1][j-1] + arr[i], arr[i]});
   }
}
```
Merge Sort
```java
void sort(int[] nums, int lo, int hi) {
    int mid = (lo + hi) / 2;
    /****** 分 ******/
    // 对数组的两部分分别排序
    sort(nums, lo, mid);
    sort(nums, mid + 1, hi);
    /****** 治 ******/
    // 合并两个排好序的子数组
    merge(nums, lo, mid, hi);
}
```


Reference:
* https://hackernoon.com/14-patterns-to-ace-any-coding-interview-question-c5bb3357f6ed
* https://github.com/SeanPrashad/leetcode-patterns
* https://leetcode.com/discuss/general-discussion/458695/dynamic-programming-patterns
