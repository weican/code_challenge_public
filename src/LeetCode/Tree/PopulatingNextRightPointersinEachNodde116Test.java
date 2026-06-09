package LeetCode.Tree;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class PopulatingNextRightPointersinEachNodde116Test {


    Node node;
    @Before
    public void beforeRun() {
        node = new Node(1);
        node.right = new Node(3);
        node.left = new Node(2);
    }

    @Test
    public void connect() {
        PopulatingNextRightPointersinEachNodde116 pop116 = new PopulatingNextRightPointersinEachNodde116();
        pop116.connect(node);
        System.out.println(node.toString());
    }
}