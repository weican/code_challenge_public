package LeetCode.ArrayAndString;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz412 {
    public List<String> fizzBuzz(int n) {
        List<String> tmp = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if ((i % 15) == 0) {
                tmp.add("FizzBuzz");
            } else if ((i % 3) == 0) {
                tmp.add("Fizz");
            } else if ((i % 5) == 0) {
                tmp.add("Buzz");

            } else {
                tmp.add(String.valueOf(i));
            }
        }

        return tmp;
    }
}
