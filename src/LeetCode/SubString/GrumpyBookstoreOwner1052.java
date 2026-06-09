package LeetCode.SubString;

import java.util.Arrays;

public class GrumpyBookstoreOwner1052 {
    /*
    Today, the bookstore owner has a store open for customers.length minutes.  Every minute, some number of customers (customers[i])
    enter the store, and all those customers leave after the end of that minute.

On some minutes, the bookstore owner is grumpy.  If the bookstore owner is grumpy on the i-th minute, grumpy[i] = 1,
otherwise grumpy[i] = 0.  When the bookstore owner is grumpy, the customers of that minute are not satisfied,
otherwise they are satisfied.

The bookstore owner knows a secret technique to keep themselves not grumpy for X minutes straight, but can only use it once.

Return the maximum number of customers that can be satisfied throughout the day.



Example 1:

Input: customers = [1,0,1,2,1,1,7,5], grumpy = [0,1,0,1,0,1,0,1], X = 3
Output: 16
Explanation: The bookstore owner keeps themselves not grumpy for the last 3 minutes.
The maximum number of customers that can be satisfied = 1 + 1 + 1 + 1 + 7 + 5 = 16.


Thanks for celticrocks's a neat solution, the following is a more detailed explanation.
How to look for the suitable Sliding Window is the key to solve the question.

Well, the Sliding Window refer to unsatisfied customers, as follows:

        Item
        Array Index i	0	1	2	3	4	5	6	7
        customers[ i ]	1	0	1	2	1	1	7	5
        grumpy[ j ]	    0	1	0	1	0	1	0	1
unsatisfied customers	0	0	0	2	0	1	0	5

unsatisfied customers = customers[ i ] * grumpy[ i ]

We need to find out the maximum number of unsatisfied customers who will change from unhappy to happy by the bookstory owner's a secret techniquon on the last x mins, for example:

When X = 3 min				Sum
                0	0	0	0
                0	0	2	2
                0	2	0	2
                2	0	1	3
                0	0	2	2
                0	1	0	1
                1	0	5	6
Finally, we have sought the result that 1 + 0 + 5 = 6, it is the maximum.

     */
    public int maxSatisfied(int[] customers, int[] grumpy, int X) {
        int totalCustomersNum = 0;
        int totalSatisfied = 0;
        int convert = 0;
        int maxConvert = 0;
        int len = customers.length;
        // calculate total customers
        totalCustomersNum = Arrays
                .stream(customers)
                .sum();
        // calculate total unsatisfied customers
        for(int i = 0; i < len; i++) {
            totalSatisfied += customers[i] * grumpy[i];
        }
        
        for(int k = 0; k < len; k++) {
            convert += customers[k] * grumpy[k];
            if(k > X - 1) {
                convert -= customers[k - X] * grumpy[k - X];  // move forward the Sliding Window and subtract the former
            }
            maxConvert = Math.max(maxConvert, convert);
        }

        return totalCustomersNum - totalSatisfied + maxConvert;
    }

    public int maxSatisfied2(int[] customers, int[] grumpy, int X) {
        int gain = 0, sum = 0, res = 0;
        for (int i = 0; i < customers.length; ++i) {
            if (grumpy[i] == 0)
                sum += customers[i];          // the sum of all customers without angry
            else
                gain += customers[i];          // total of satisfied customer

            // Sliding window
            if (i >= X && grumpy[i - X] == 1)  // 確認前 x 個element是不是 grumpy
                gain -= customers[i - X];      // 如果是，則減去 i - x 的 value, move on to next grumpy[i - x]
            res = Math.max(res, gain);         // 取得最大不滿意的客戶
        }
        return sum + res;
    }
}
