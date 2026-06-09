package LeetCode.DP;

public class PalindromicSubstrings647 {
    //https://leetcode.com/problems/palindromic-substrings/discuss/105688/Very-Simple-Java-Solution-with-Detail-Explanation
    public int countSubstrings(String str) {

        if(str == null || str.length() == 0)
            return 0;

        int count = 0;

        for(int i = 0; i < str.length(); i++) {
            count += countPalindromes(str, i, i); //To check the palindrome of odd length palindromic sub-string
            count += countPalindromes(str, i, i +1); //To check the palindrome of even length palindromic sub-string
        }
        return count;
    }

    private int countPalindromes(String str, int i, int j) {
        int count = 0;
        while(i >= 0 && j < str.length() && str.charAt(i) == str.charAt(j)) {  //Check for the palindrome string
            i--; //Increment the count if palindromin substring found
            j++; //To trace string in left direction
            count++; //To trace string in right direction
        }
        return count;
    }

    public int countSubstrings2(String str) {
        int n = str.length();
        int res = 0;

        boolean[][] dp = new boolean[n][n];

        for(int i = n -1; i >= 0; i--) {
            for(int j = i; j < n; j++) {
                dp[i][j] = str.charAt(i) == str.charAt(j) && (j - i + 1 < 3 || dp[i+1][j-1]);
                if(dp[i][j])
                    res++;
            }
        }

        return res;


    }
}
