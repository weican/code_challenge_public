package LeetCode.BucketSort;

public class ValidAnagram242 {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) return false;

        int[] res1 = new int[26];
        int[] res2 = new int[26];

        for(int i  = 0; i < s.length(); i++) {
            res1[s.charAt(i) - 'a']++;
            res2[t.charAt(i) - 'a']++;
        }

        for(int i = 0; i < res2.length; i++) {
            if(res1[i] != res2[i]) return false;

        }
        return true;

    }
}
