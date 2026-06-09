package LeetCode;

import org.junit.Test;

import static org.junit.Assert.*;

public class BrowserHistoryTest {

    @Test
    public void visit() {

        BrowserHistory obj = new BrowserHistory("leetcode.com");
        obj.visit("google.com");
        obj.visit("facebook.com");
        obj.visit("youtube.com");
        String param_2 = obj.back(1);
        System.out.println(param_2);
        String param_3 = obj.back(1);
        System.out.println(param_3);
        obj.visit("Linkedin.com");
        param_3 = obj.forward(1);
        System.out.println(param_3);
    }
}