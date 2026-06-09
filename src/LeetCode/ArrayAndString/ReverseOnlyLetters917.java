package LeetCode.ArrayAndString;

public class ReverseOnlyLetters917 {
    public String reverseOnlyLetters(String s) {
        int len = s.length();
        int l = 0;
        int r = len -1;
        char[] sArray = s.toCharArray();

        while(l < r) {
            if(Character.isLetter(sArray[l])) {
                if(Character.isLetter(sArray[r])) {
                    char tmp = sArray[l];
                    sArray[l] = sArray[r];
                    sArray[r] = tmp;

                    r--;
                    l++;
                } else r--;
            } else l++;

        }

        return new String(sArray);

    }

}
