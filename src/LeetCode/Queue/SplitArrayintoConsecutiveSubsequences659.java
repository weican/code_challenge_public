package LeetCode.Queue;

import java.util.HashMap;

//leetcode submit region begin(Prohibit modification and deletion)
class SplitArrayintoConsecutiveSubsequences659 {

    /*
    总共有两种情况：

1、当前元素 v 自成一派，「以自己开头」构成一个长度至少为 3 的序列。

比如输入 nums = [1,2,3,6,7,8]，遍历到元素 6 时，它只能自己开头形成一个符合条件的子序列 [6,7,8]。

2、当前元素 v 接到已经存在的子序列后面。

比如输入 nums = [1,2,3,4,5]，遍历到元素 4 时，它只能接到已经存在的子序列 [1,2,3] 后面。它没办法自成开头形成新的子序列，因为少了个 6。

但是，如果这两种情况都可以，应该如何选择？

比如说，输入 nums = [1,2,3,4,5,5,6,7]，对于元素 4，你说它应该形成一个新的子序列 [4,5,6] 还是接到子序列 [1,2,3] 后面呢？

显然，nums 数组的正确划分方法是分成 [1,2,3,4,5] 和 [5,6,7]，所以元素 4 应该优先判断自己是否能够接到其他序列后面，如果不行，再判断是否可以作为新的子序列开头。

这就是整体的思路，想让算法代码实现这两个选择，需要两个哈希表来做辅助：

freq 哈希表帮助一个元素判断自己是否能够作为开头，need 哈希表帮助一个元素判断自己是否可以被接到其他序列后面。

freq 记录每个元素出现的次数，比如 freq[3] == 2 说明元素 3 在 nums 中出现了 2 次。

那么如果我发现 freq[3], freq[4], freq[5] 都是大于 0 的，那就说明元素 3 可以作为开头组成一个长度为 3 的子序列。

need 记录哪些元素可以被接到其他子序列后面。

比如说现在已经组成了两个子序列 [1,2,3,4] 和 [2,3,4]，那么 need[5] 的值就应该是 2，说明对元素 5 的需求为 2。

還是看不懂 !!!
     */
    public boolean isPossible(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Integer> need = new HashMap<>();
        // 统计 nums 中元素的频率
        for(int n : nums) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }

        for(int n : nums) {
            // 已经被用到其他子序列中(排除)
            if (freq.get(n) == 0) {
                continue;
            }

            // put in a exist list
            // 先判断 n 是否能接到其他子序列后面
            if(need.containsKey(n) && need.get(n) > 0) {
                // n 可以接到之前的某个序列后面
                //对n的需求减一
                freq.put(n, freq.get(n) - 1);
                need.put(n, need.get(n) -1 );
                //对n+1的需求加一
                need.put(n+1, need.getOrDefault(n+1, 0) + 1);

            } else if(freq.containsKey(n)&&  freq.containsKey(n+1)&&freq.containsKey(n+2)
                    && freq.get(n) > 0 && freq.get(n + 1) > 0 && freq.get(n+2) > 0) {
                // 将 n 作为开头，新建一个长度为 3 的子序列 [n,n+1,n+2]
                freq.put(n, freq.get(n) -1);
                freq.put(n + 1, freq.get(n+1) -1);
                freq.put(n + 2, freq.get(n+2) -1);
                // 对 n + 3 的需求加一
                need.put(n+3, need.getOrDefault(n+3, 0) + 1);
            }
            else return false;     // 两种情况都不符合，则无法分配
        }

        return true;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
