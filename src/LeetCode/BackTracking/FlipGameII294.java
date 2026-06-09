package LeetCode.BackTracking;

public class FlipGameII294 {
    /*
    You are playing the following Flip Game with your friend: Given a string that contains only these two characters: + and -,
    you and your friend take turns to flip two consecutive "++" into "--". The game ends when a person can no longer make a move
    and therefore the other person will be the winner.


Write a function to determine if the starting player can guarantee a win.


For example, given s = "++++", return true. The starting player can guarantee a win by flipping the middle "++" to become "+--+".


Follow up:
Derive your algorithm's runtime complexity.

input: a string with only + and - two kinds of characters
output: for a given input, based on the game rule, return whether there is one strategy that can make the first player win,
if yes, return true, if there is none, return false

corner: when the string if null, return false
We will first change the string to a character array. And apply Backtracking algorithm to solve it.
The starting point of the first player will iterate from 0 to arr.length - 2, when he finds two consecutive ++,
he will soon change it into --.
Then the second player will do the same thing, so we pass current changed array to the second player,
and he will receive a result: boolean otherWin = helper(arr);
If the second player will win, means he will return a true to upper level, the first player should recover his current
strategy by change the -- to original ++,
and keep moving i to next step, so that he can find other strategy that will make himself finally win the game,
as long as there is just one strategy make it happen, the final result will be true, otherwise, it will be false.

作者：不会停的蜗牛
链接：https://www.jianshu.com/p/67da2195dfd3
来源：简书
简书著作权归作者所有，任何形式的转载都请联系作者获得授权并注明出处。

Reference: https://medium.com/leetcode-%E6%BC%94%E7%AE%97%E6%B3%95%E6%95%99%E5%AD%B8/013-leetcode-294-%E6%BC%94%E7%AE%97%E6%B3%95-flip-game-ii-%E7%BF%BB%E8%BD%89%E9%81%8A%E6%88%B2-99053b8d0ab5
 [
  "++++"  //init
  "--++", //第一個人轉完以後->準備移交給第二位
  "+--+", //第二個人轉完以後->準備移交回第一位
  "++--"  //第一個人再轉完以後->給第二位,但已經無法再轉了,所以回true
 ]
這題一直使用遞迴去處理就可以，只要去判斷轉到我們第一個人身上的時候是不是沒有解就好了，那我們只要在遞迴的時候用293的算法去重複判斷就可以了，
當我在可以把++變成--那一層去判斷下一個能否在做交換就可以知道答案囉，下面代碼演示一變給各位看:

     */
    public boolean canWin(String s){
        if(s.length() == 0 || s == null) return  false;

        return helper(s.toCharArray());
    }

    boolean helper(char[] arr) {

        for(int i = 1; i< arr.length; i++){

            if(arr[i] == '+' && arr[i-1] == '+') {
                arr[i] = '-';
                arr[i-1] = '-';
                boolean isWin = helper(arr); //2人轮流
                arr[i] = '+'; //返回到upper level后恢复＋号
                arr[i-1] = '+';

                if(!isWin)
                   return true; //直到找到某一种走法可以让另一人false，最终整体返回的值为true，此时第一人赢
            }


        }

        return false; //如果遍历到头没有＋＋对了，而且几种走法都一直找不到赢的走法了，第一人就最终false

    }
}
