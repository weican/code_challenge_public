package LeetCode.Math;

public class PassthePillow2582 {
    public int passThePillow(int n, int time) {
        int curr = 1;
        int currTime = 0;

        while(currTime < time) {
            while(curr < n && currTime < time) {
                curr++;
                currTime++;
            }

            while(curr > 1 && currTime < time) {
                curr--;
                currTime++;
            }

        }

        return curr;
    }
}
