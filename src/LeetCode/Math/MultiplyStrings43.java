package LeetCode.Math;

public class MultiplyStrings43 {


    /*
     j      1 2 3
     i    *   4 5
          ________
              1 5
            1 0
          0 5
            1 2
          0 8
        0 4
      ____________
        0 5 5 3 5

    if j = [2] = 3
       i = [0] = 4
       j * i = 12

       整个计算过程大概是这样，有两个指针 i，j 在 num1 和 num2 上游走，计算乘积，同时将乘积叠加到 res 的正确位置
       如何将乘积叠加到 res 的正确位置，或者说，如何通过 i，j 计算 res 的对应索引呢？
       其实，细心观察之后就发现，num1[i] 和 num2[j] 的乘积对应的就是 res[i+j] 和 res[i+j+1] 这两个位置。
     */

    public String multiply(String num1, String num2) {
        int m = num1.length(), n = num2.length();
        // 结果最多为 m + n 位数
        int[] res = new int[m+n];
        // 从个位数开始逐位相乘
        for(int i = m-1; i >= 0; i--){
            for(int j = n-1; j >= 0; j--){
                int sum = (num1.charAt(i)-'0')*(num2.charAt(j)-'0');
                // 乘积在 res 对应的索引位置
                int p1 = i+j, p2 = i+j+1;
                // 叠加到 res 上
                sum += res[p2];
                res[p2] = sum%10;
                res[p1] += sum/10;
            }
        }

        int i = 0;
        // 结果前缀可能存的 0（未使用的位）
        // 0 - > len, find the location which 000134, i = 2, because 000
        while(i < res.length && res[i] ==0) {
            i++;
        }
        // 将计算结果转化成字符串
        StringBuilder sb = new StringBuilder();
        for(; i < res.length; i++) {
            sb.append(res[i]+"");
        }
        return sb.length() == 0? "0" : sb.toString();
    }
}
