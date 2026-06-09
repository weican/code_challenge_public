
DP 通常考題都是求最佳解，第n解或者是組合解，尤其是大問題可以被分解成小問題。每個大問題分解成小問題都是有關連性，並不是獨立的子問題。

‌
DP 和Recursive 基本相同，主要不同地方是DP 會在進入recursive 之前檢查cache，假如之前做過就會return 之前的cache

Divide and Conquer (D & C) vs Dynamic Programming (DP)
Both paradigms (D & C and DP) divide the given problem into subproblems and solve subproblems.
How to choose one of them for a given problem? Divide and Conquer should be used when same subproblems are not evaluated many times.
Otherwise Dynamic Programming or Memoization should be used. For example, Binary Search is a Divide and Conquer algorithm,
we never evaluate the same subproblems again.
On the other hand, for calculating nth Fibonacci number, Dynamic Programming should be preferred (See this for details).


Recursive 解題公式
int cal2(int i, int n, int[] temp) {
 if (i > n) return 0; //終止條件
 if (i == n) return 1;

 if (temp[i] > 0)
  return temp[i];

 temp[i] = cal2(i + 1, n, temp) + cal2(i + 2, n, temp); // 進入Recursive

 // do something code
 //如果是組合題，通常會有2 loops

 return temp[i];
}


DP 改為用Iterator 解題
  public int climbStairs(int n) {
   /*

      3
      2 + 1
      1 + 2
      1 + 1 + 1


    */

   if (n == 0) return 0;

   int[] temp = new int[n + 1];
   temp[0] = 1; //Initial value
   temp[1] = 2;
   for (int i = 2; i < n; i++) { //Sep up a loop instead of recursive function
    temp[i] = temp[i - 1] + temp[i - 2]; //基於現有的value 得到 new value
   }
   return temp[n - 1];
  }