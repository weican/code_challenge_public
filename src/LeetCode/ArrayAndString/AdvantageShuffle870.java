package LeetCode.ArrayAndString;

import java.util.Arrays;
import java.util.PriorityQueue;

public class AdvantageShuffle870 {
    /*
   我们暂且把田忌的一号选手称为 T1，二号选手称为 T2，齐王的一号选手称为 Q1。

如果 T2 能赢 Q1，你试图保存己方实力，让 T2 去战 Q1，把 T1 留着是为了对付谁？

显然，你担心齐王还有战力大于 T2 的马，可以让 T1 去对付。

但是你仔细想想，现在 T2 已经是可以战胜 Q1 的，Q1 可是齐王的最快的马耶，齐王剩下的那些马里，怎么可能还有比 T2 更强的马？

所以，没必要节约，最后我们得出的策略就是：

将齐王和田忌的马按照战斗力排序，然后按照排名一一对比。如果田忌的马能赢，那就比赛，如果赢不了，那就换个垫底的来送人头，保存实力。
    */
    public int[] advantageCount(int[] nums1, int[] nums2) {
        // 给 nums2 降序排序
        PriorityQueue<int[]> maxPq = new PriorityQueue<>(
                (int[] p1, int[] p2) -> {
                    return p2[1] - p1[1];
                }
        );
        for(int i = 0; i < nums2.length; i++) {
            maxPq.offer(new int[] {i, nums2[i]});
        }
        // 给 nums1 升序排序
        Arrays.sort(nums1);
        // nums1[left] 是最小值，nums1[right] 是最大值
        int l = 0, r = nums1.length - 1;
        int[] res = new int[nums1.length];

        while(!maxPq.isEmpty()) {
            int[] pair = maxPq.poll();
            // maxval 是 nums2 中的最大值，i 是对应索引
            int i = pair[0], maxVal = pair[1];
            if(maxVal < nums1[r]) {
                // 如果 nums1[right] 能胜过 maxval，那就自己上
                res[i] = nums1[r];
                r--;
            } else {
                // 否则用最小值混一下，养精蓄锐
                res[i] = nums1[l];
                l++;
            }

        }

        return res;

    }
}
