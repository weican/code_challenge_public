package LeetCode.ArrayAndString;

public class AddStrings415 {
    /*
    Given two non-negative integers num1 and num2 represented as string, return the sum of num1 and num2.

Note:

The length of both num1 and num2 is < 5100.
Both num1 and num2 contains only digits 0-9.
Both num1 and num2 does not contain any leading zero.
You must not use any built-in BigInteger library or convert the inputs to integer directly.
     */

    public String addStrings(String num1, String num2) {
        String res = "";

        int m = num1.length() - 1;
        int n = num2.length() - 1;
        int carry = 0;

        while (m >= 0 || n >= 0 || carry != 0) {
            int i = m < 0? 0 : num1.charAt(m) - '0';
            int j = n < 0? 0 : num2.charAt(n) - '0';

            int sum = i + j + carry;
            carry = sum / 10;
            res =sum % 10 + res;

            m--;
            n--;
        }

        return res;
    }

    public String addStrings2(String num1, String num2) {
/*
我们以1254和147相加为例来看看竖式加法：

  1 2 5 4
+   1 4 7
---------
  1 4^0^1

Out: 1401
Note: ^ 符号代表低位产生进位
下面来说说竖式加法的几个要注意的地方：

低位对齐，即以字符串尾对齐；
加法仅为0-9与0-9间的数字相加，除此之外还要带上低位的进位；
低位的进位只可能是0或1，且初始为0；
加法可能产生进位，但进位最多为1（0-9与0-9间的数字相加，再加上进位，最大为19）。

想要低位对齐，就同步从两个字符串的最后一个字符向前遍历，直到两个字符串均遍历完成。若中途有一个字符串遍历完成，则此后将此字符串的字符认作0。
定义变量carry记录低位的进位，初始值为0。
每次遍历时，将carry更新为加上两个字符值之后的值，再以carry的个位的数字作为当前位置的结果，更新carry为其十位上的数字（进位）。
遍历字符串完成后，如果carry为1（最高位有进位），则将1添加到结果。
输出结果。
 */
        StringBuilder str = new StringBuilder();
        int n = num1.length() - 1;
        int m = num2.length() - 1;
        int carry = 0;

        while (n >= 0 || m >= 0) {
            int sum = carry;
            if(n >= 0) {
                sum += num1.charAt(n) - '0';
                n--;
            }
            if(m >= 0) {
                sum += num2.charAt(m) - '0';
                m--;
            }
            str.append(sum%10);
            carry = sum/10;
        }
        if(carry != 0) {
            str.append(carry);
        }
        return str.reverse().toString();

    }
}
