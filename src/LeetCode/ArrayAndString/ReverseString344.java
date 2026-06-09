package LeetCode.ArrayAndString;

public class ReverseString344 {
    public void reverseString(char[] s) {

        int left = 0, right = s.length -1;
        while(left < right) {
            char tmp = s[left];
            s[left++] = s[right];
            s[right--] = tmp;
        }
    }

    public void reverseString1(char[] s) {
        int left = 0, right = s.length -1;
        while(left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
}
