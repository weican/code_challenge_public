package LeetCode.BackTracking;

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

public class WordSearch79Test {

    @Test
    public void exist() {
        WordSearch79 wordSearch79 = new WordSearch79();
        char[][] arr = new char[][] {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        Assert.assertEquals(true, wordSearch79.exist(arr, "ABCCED"));
    }
}