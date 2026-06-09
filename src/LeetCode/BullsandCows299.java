package LeetCode;

public class BullsandCows299 {
    public String getHint(String secret, String guess) {
        int cow = 0;
        int bull = 0;
        int count[] = new int[10];  // bucket
        for(int i = 0; i < secret.length(); i++) {
            if(secret.charAt(i) == guess.charAt(i))
                bull++;
            else {
                if(count[secret.charAt(i) - '0']++ < 0) {   // +1 依然小於0 代表有相同的數字
                    cow++;
                }
                if(count[guess.charAt(i) - '0']-- > 0) { // -1 之後依然大於0 代表有相同的數字
                    cow++;
                }

            }
        }
        return bull+"A"+cow+"B";
    }
}
