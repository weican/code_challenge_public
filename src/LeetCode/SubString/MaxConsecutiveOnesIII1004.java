package LeetCode.SubString;

public class MaxConsecutiveOnesIII1004
{
    public int longestOnes(int[] A, int K) {

        /*
        0,1,2,3,4,5,6,7,8,9,10
        1,1,1,0,0,0,1,1,1,1,0


        假設全部都是0 ，但K = 2 所以至少有兩個1
        right 一直向右移動, 遇到0 就把zeroCount++
        當zeroCount > K 則代表有超過K個 就進入while
        left要向右移動，現在位置是0的話，代表占用到zeroCount  如果是就zeroCount--

         */

        // 2 刷
        int max = 0;
        int zeroCount = 0; // zero count in current window
        int left = 0; // slow pointer

        for(int right = 0; right < A.length; right++) {
            if(A[right] == 0) { // move forward right, if current is 0, increase the zeroCount
                zeroCount++;
            }
            // when current window has more than K, the window is not valid any more
            // we need to loop the slow pointer until the current window is valid
            while(zeroCount > K) {
                if(A[left] == 0)  {  // move to next position and if current is 0
                    zeroCount--;
                }
                left++;
            }
            // + 1 因為是從0開始移動
            max = Math.max(max, right - left + 1);  // everytime we get here, the current window is valid
        }
        return max;
    }
}
