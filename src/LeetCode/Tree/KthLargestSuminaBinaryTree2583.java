package LeetCode.Tree;

import java.util.*;

public class KthLargestSuminaBinaryTree2583 {

    public long kthLargestLevelSum(TreeNode root, int k) {

        Queue<TreeNode> queue = new LinkedList<>();
        List<Long> list = new ArrayList<>();
        queue.offer(root);
        //BFS
        while(!queue.isEmpty()) {
            long sum = 0;

            int size = queue.size();
            for(int i = 0; i < size; i++) {
                if (queue.peek().left != null) {
                    queue.offer(queue.peek().left);
                }
                if (queue.peek().right != null) {
                    queue.offer(queue.peek().right);
                }
                sum += queue.poll().val;
            }

            list.add(sum);
        }

        Collections.sort(list);

        return list.size() < k? -1 : list.get(list.size() - k);
    }
}
