package LeetCode.Greedy;

public class StringWithoutAAAorBBB984 {

    public String strWithout3a3b(int a, int b) {
        StringBuilder sb = new StringBuilder();
        int size = a + b;
        int aCount =0, bCount = 0;
        for(int i = 0; i < size; i++) {
            if((a >= b && aCount != 2) || bCount ==2) {
                sb.append("a");
                a--;
                aCount++;
                bCount = 0;
            } else if((b >= a && bCount != 2) || aCount == 2) {
                sb.append("b");
                b--;
                bCount++;
                aCount = 0;
            }
        }


        return sb.toString();
    }
}
