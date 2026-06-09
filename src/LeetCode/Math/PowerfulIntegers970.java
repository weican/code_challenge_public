package LeetCode.Math;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class PowerfulIntegers970 {

    public List<Integer> powerfulIntegers(int x, int y, int bound) {

        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; Math.pow(x, i) < bound; i++) {
            for(int j = 0; Math.pow(y, j) < bound; j++) {
                int sum = (int)Math.pow(x,i) + (int)Math.pow(y, j);
                if(sum <= bound) {
                    set.add(sum);
                }
                if(y == 1) { // 1 ^ n always is one, it is loop
                    break;
                }
            }
            if(x == 1) {
                break;
            }
        }

        return new ArrayList<>(set);
    }
}
