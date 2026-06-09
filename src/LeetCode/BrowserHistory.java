package LeetCode;

import java.util.ArrayList;
import java.util.List;

public class BrowserHistory {
    List<String> history = new ArrayList<>();
    Integer cur = 0;
    public BrowserHistory(String homepage) {
        history.add(homepage);
        cur = history.size();
    }

    public void visit(String url) {
        history.add(url);
        cur = history.size();
    }

    public String back(int steps) {

        if(cur - steps < 0) {
            cur = 0;
            return history.get(0);
        } else {
            cur -= steps;
            return history.get(cur -1);
        }
    }

    public String forward(int steps) {

        if(steps + cur > history.size()) {
            return history.get(history.size() -1);
        } else {
            cur += steps;
            return history.get(cur -1);
        }
    }
}