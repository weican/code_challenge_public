package LeetCode.DP;

import java.util.Arrays;

public class UniquePaths62 {

    public int run(int m, int n) {


        /*
         start    m n
           X   - (1,0)
           |       |
          (0,1) (1,1) target

        so we can see what the tree,  we will implement it.
            1,1
            / \
          1,0  0,1
         /       \
        0,0      0,0
         */

        return cal(m,n);
    }

    public int cal(int m, int n) {
        if(m <= 0 || n <= 0) return 0;
        if(m == 1 || n == 1) return 1;

        return cal(m - 1, n) + cal(m, n - 1);
    }

    public int run2(int m, int n) {
        /*
           x        - [1][0] = 1
           |             |
          [0][1] = 1 - [1][1] = 1 + 1
           |             |
          [0][2] = 1 - [1][2] = 2 + 1
         */


        Integer[][] res = new Integer[m][n];
        for (int i = 0; i < m; i++) {
            res[i][0] = 1;
        }

        for (int i = 0; i < n; i++) {
            res[0][i] = 1;
        }


        for(int i = 1; i < m; i++) {
            for(int j = 1; j < n; j++) {
                res[i][j] = res[i - 1][j] + res[i][j - 1];
            }
        }

        return res[m-1][n-1];

    }

}
