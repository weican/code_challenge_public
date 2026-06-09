package LeetCode.DFS_BFS;


public class CountCompleteTreeNodes222 {

    //https://blog.csdn.net/jmspan/article/details/51056085
    public int countNodes(TreeNode root) {
       return helper(root);
    }

    private int helper(TreeNode root) {
        if(root == null)
            return 0;

        int count = 1;
        count += helper(root.left);
        count += helper(root.right);

        return count;
    }

    public int countNodes2(TreeNode root) {
        if(root == null) return 0;

        int left = 0, right = 0;
        TreeNode pLeft = root, pRight = root;
        while(pLeft !=null) {
            pLeft = pLeft.left;
            left++;
        }

        while(pRight != null) {
            pRight = pRight.right;
            right++;
        }

        if(left == right) {
            return (int) Math.pow(2, right) -1;

        } else {
            return countNodes2(root.left) + countNodes2(root.right) + 1;
        }

    }
    public int countNodes3(TreeNode root) {
        if(root == null) return 0;
        TreeNode r = root, l = root;
        int hr = 0, lr = 0;
        while(r != null) {
            hr++;
            r = r.right;
        }
        while(l != null) {
            lr++;
            l = l.left;
        }
        if(lr == hr) {
            return (int)Math.pow(2, lr) -1;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);
    }


}
