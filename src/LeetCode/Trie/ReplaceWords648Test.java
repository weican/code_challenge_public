package LeetCode.Trie;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class ReplaceWords648Test {

    @Test
    public void replaceWords() {
        ReplaceWords648 replaceWords648 = new ReplaceWords648();
        List<String> list = new ArrayList<>(Arrays.asList("cat","bat","rat"));

        String s = replaceWords648.replaceWords(list, "the cattle was rattled by the battery");
        System.out.println(s);
        assertEquals("the cat was rat by the bat",s);

    }
}