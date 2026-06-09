package LeetCode.ArrayAndString;

import java.util.HashMap;
import java.util.Map;

public class XofaKindinaDeckofCards914 {
    public boolean hasGroupsSizeX(int[] deck) {
        HashMap<Integer, Integer> hash = new HashMap<>();
        for(int d : deck) {
            hash.put(d, hash.getOrDefault(d, 0) + 1);
        }

        int res = 0;
        for(int n : hash.values()) {
            res = gcd(n, res);
        }
        return res > 1;
    }

    int gcd(int a, int b) {
        return b > 0? gcd(b, a%b): a;
    }
}
