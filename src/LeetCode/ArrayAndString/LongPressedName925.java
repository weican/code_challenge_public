package LeetCode.ArrayAndString;

public class LongPressedName925 {

    public boolean isLongPressedName(String name, String typed) {
        int i = 0;
        int j = 0;
        int nLen = name.length();
        int typedLen = typed.length();
        char last = '@';
        while (j < typedLen) {
            if(i < nLen && name.charAt(i) == typed.charAt(j)) { //兩者相等
                i++;
                last = typed.charAt(j);
            } else if(j == 0 || typed.charAt(j) != last) { // 兩者不相等時， typed j and j-1 應該是連續且相等的, j = 0 表示第一個字就不相等
                return false;
            }

            j++; // move to next and compare the char
        }

        return i == nLen;
    }
}
