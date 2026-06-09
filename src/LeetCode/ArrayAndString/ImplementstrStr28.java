package LeetCode.ArrayAndString;

public class ImplementstrStr28 {
    public int strStr(String haystack, String needle) {

        if (needle.length() == 0)
            return 0;
        if (haystack.length() == 0)
            return -1;
        if (haystack.length() < needle.length())
            return -1;


        for (int i = 0; i < haystack.length(); i++) { // The length of haystack

            // no enough places for needle after i
            if(needle.length() + i > haystack.length()) break;

            for (int j = 0; j < needle.length(); j++) { // The length of needle
                if (haystack.charAt(i + j) != needle.charAt(j)) {
                    break; // doesn't match
                }

                if (j == needle.length() - 1)
                    return i;
            }

        }

        return -1;

    }
}
