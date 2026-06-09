package LeetCode.HashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class DesignaNumberContainerSystem2349 {

    private Map<Integer, TreeSet<Integer>> numToIndices = new HashMap<>();
    private Map<Integer, Integer> indexToNum = new HashMap<>();

    public DesignaNumberContainerSystem2349() {
    }

    public void change(int index, int number) {
        if (indexToNum.containsKey(index)) {
            int old = indexToNum.get(index);
            numToIndices.get(old).remove(index);
            if (numToIndices.get(old).isEmpty()) {
                numToIndices.remove(old);
            }
        }
        indexToNum.put(index, number);
        numToIndices.computeIfAbsent(number, s -> new TreeSet<>()).add(index);
    }

    public int find(int number) {
        if(numToIndices.containsKey(number)) {
            return numToIndices.get(number).first();
        }

        return -1;
    }
}
