package LeetCode.SubString;

public class ConsecutiveCharacters1446 {
    public int maxPower(String s) {

        int max = 0;
        char prev = s.charAt(0);
        int count = 0;
        for(int i = 0; i < s.length(); i++) {

            if(s.charAt(i) == prev) {
                count++;

            } else {
                count = 1;
                prev = s.charAt(i);
            }
            max = Math.max(max, count);

        }


        return max;
    }
}
