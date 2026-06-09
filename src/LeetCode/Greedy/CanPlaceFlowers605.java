package LeetCode.Greedy;

public class CanPlaceFlowers605 {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        /*

        Suppose you have a long flowerbed in which some of the plots are planted and some are not. However,
        flowers cannot be planted in adjacent plots - they would compete for water and both would die.

Given a flowerbed (represented as an array containing 0 and 1, where 0 means empty and 1 means not empty),
and a number n, return if n new flowers can be planted in it without violating the no-adjacent-flowers rule.

Example 1:
Input: flowerbed = [1,0,0,0,1], n = 1
Output: True
Example 2:
Input: flowerbed = [1,0,0,0,1], n = 2
Output: False
Note:
The input array won't violate no-adjacent-flowers rule.
The input array size is in the range of [1, 20000].
n is a non-negative integer which won't exceed the input array size.
        使用贪心算法。

        使用贪心的思想去解决，即只要位置满足条件就立即插入1，直到n == 0或者数组遍历完毕。
        同时需要考虑首位和末位是零的情况。
        判断条件即判断左右两边分别均是0，只要插入了位置该位置则置1.
         */

        for(int index = 0; index < flowerbed.length && n > 0; index++) {
            if(flowerbed[index] == 0) {  //current position is 0
               if(index == 0 || flowerbed[index -1] == 0) { // check last one
                   if(index == flowerbed.length -1 || flowerbed[index+1] == 0) {  //check next one
                       n--;
                       flowerbed[index] = 1;
                   }
               }
            }
        }

        return n == 0;
    }
}
