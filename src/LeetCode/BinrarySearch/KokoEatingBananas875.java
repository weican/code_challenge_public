package LeetCode.BinrarySearch;

public class KokoEatingBananas875 {
    //https://youtu.be/482T9C0oPZc
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right  = 10000000+1;

        // left = minimum speed
        //right = maximum speed
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (eatAll(piles, mid) <= h) {
                right = mid;
            }
            else {
                left = mid + 1;
            }
        }
        return left;
    }
    // 定义：速度为 x 时，需要 f(x) 小时吃完所有香蕉
    // f(x) 随着 x 的增加单调递减
    // 尋找是否可以全部在h 小時用speed吃完
    int eatAll(int[] piles, int speed) {
        int hours = 0;
        for(int i = 0; i < piles.length; i++) {
            hours += piles[i] /speed;
            if(piles[i] % speed > 0) {
                hours++;
            }
        }
        return hours;
    }
}
