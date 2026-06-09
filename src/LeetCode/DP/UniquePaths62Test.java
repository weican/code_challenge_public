package LeetCode.DP;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class UniquePaths62Test {

    UniquePaths62 uniquePaths62 = new UniquePaths62();

    @Test
    public void run() {
        Assert.assertEquals(3, uniquePaths62.run(3,2));
        Assert.assertEquals(28, uniquePaths62.run(7,3));

    }

    @Test
    public void run2() {
        Assert.assertEquals(3, uniquePaths62.run2(3,2));
        Assert.assertEquals(28, uniquePaths62.run2(7,3));

    }
}