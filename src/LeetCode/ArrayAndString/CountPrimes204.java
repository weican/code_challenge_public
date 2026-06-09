package LeetCode.ArrayAndString;

public class CountPrimes204 {
    /*
    Count the number of prime numbers less than a non-negative number, n.

Example:

Input: 10
Output: 4
Explanation: There are 4 prime numbers less than 10, they are 2, 3, 5, 7.
     */
    /*
    解题方法就在第二个提示 埃拉托斯特尼筛法 Sieve of Eratosthenes 中
    从2开始遍历到根号n，先找到第一个质数2，然后将其所有的倍数全部标记出来，然后到下一个质数3，标记其所有倍数，
    一次类推，直到根号n，此时数组中未被标记的数字就是质数。我们需要一个 n-1 长度的 bool 型数组来记录每个数字是否被标记，
    长度为 n-1 的原因是题目说是小于n的质数个数，并不包括n。 然后来实现埃拉托斯特尼筛法，难度并不是很大，代码如下所示：
     */
    public int countPrimes(int n) {

        int res = 0;
        boolean[] notPrime = new boolean[n];

        for(int i = 2; i < n; i++) {
            if(!notPrime[i]) {
                res++;
                for(int j = 2; i * j <n; j++)
                    notPrime[i*j] = true;
            }
        }

        return res;
    }

    public int countPrimes2(int n) {

        if (n < 3) return 0;
        /*
        這算法「主要思路」與「Standard」算法是類似的，只是它巧妙的利用一些佈置來降低跑迴圈的次數，而得到近乎翻倍的效率，
        起手是類似的，就不多說了，我們直接來看第一個差異，「count」在「Standard」解法中，
        是正向計數，從 0 開始，而在此，則是反向計數，從「n/2」開始：：
         */
        int res = n / 2;
        /*
        這邊的「n / 2」是排除所有「偶數」的情況，因為只有「奇數」才有可能是「質因數」，事實上是有例外的，
        因為「1」不能算，不過「2」則必須算，互補後依然是符合「n / 2」。
         */
        boolean[] notPrime = new boolean[n];
        /*
        限制式是「i * i」，會這樣設計是為了「排除已經計算過」的情況，舉例來說，假設 i = 5，
        則 5 * 5 一定是這輪要判斷的最小值，因為 5 * 3 ，在 i = 3 時，就會因為 3 * 5 而判斷過了，
        而 「i += 2」則是為了就排除偶數；不過別忘了這邊是「反向計算」。
         */
        for(int i = 3; i * i < n; i+=2) {
            if(notPrime[i])
                continue;
            for(int j = i * i; j < n; j+= i * 2) {
                if(!notPrime[j]) {
                    res--;
                    notPrime[j] = true;
                }
            }
        }
        return res;
    }
}
