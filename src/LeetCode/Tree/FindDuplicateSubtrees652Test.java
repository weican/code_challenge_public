package LeetCode.Tree;

import com.sun.source.tree.Tree;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class FindDuplicateSubtrees652Test {
    TreeNode treeNode;

    @Before
    public void beforeRun() {
        treeNode = new TreeNode(1);
        treeNode.left = new TreeNode(2);
        treeNode.right = new TreeNode(3);
        treeNode.right.right = new TreeNode(4);
        treeNode.right.left = new TreeNode(2);
        treeNode.right.left.left = new TreeNode(4);
        treeNode.left.left = new TreeNode(4);
    }
    @Test
    public void findDuplicateSubtrees() {

        FindDuplicateSubtrees652 findDuplicateSubtrees652 = new FindDuplicateSubtrees652();

        List<TreeNode> duplicateSubtrees = findDuplicateSubtrees652.findDuplicateSubtrees(treeNode);
        for(int i = 0; i < duplicateSubtrees.size(); i++) {
            System.out.println(i  + "=" +duplicateSubtrees.get(i).val);
        }
    }
}