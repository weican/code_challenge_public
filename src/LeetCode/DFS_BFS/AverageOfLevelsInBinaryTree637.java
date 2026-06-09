package LeetCode.DFS_BFS;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class AverageOfLevelsInBinaryTree637 {

    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> list = new LinkedList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        queue.offer(root);

        while(!queue.isEmpty()) {
            int count = queue.size();
            double sum = 0.0;
            for(int i = 0; i < count; i++) {
                TreeNode cur = queue.poll();
                sum += cur.val;
                if(cur.left != null)
                    queue.offer(cur.left);
                if(cur.right != null)
                    queue.offer(cur.right);
            }

            list.add(sum/count);
        }

        return list;


    }
}
