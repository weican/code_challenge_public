package LeetCode.DP;

public class UniqueBinarySearchTrees96 {
    /*
    Given n, how many structurally unique BST's (binary search trees) that store values 1 ... n?

Example:

Input: 3
Output: 5
Explanation:
Given n = 3, there are a total of 5 unique BST's:

   1         3     3      2      1
    \       /     /      / \      \
     3     2     1      1   3      2
    /     /       \                 \
   2     1         2                 3
     */
    /*
    https://medium.com/@bill800227/leetcode-96-unique-binary-search-trees-abce6e62a7a0
    這題一開始我根本沒想到要使用Dynamic Programming (DP)來解題，因為無法想到DP最重要的transfer formula，
    但在仔細想想Binary Search Tree (BST)最重要的特性：
以k為根所形成的BST，其左子樹所有的node必定小於k，同理，右子樹所有的node必定大於k。
有了這個特性以後，我們就可以嘗試用DP來解題了！我們先定義一個DP[i]擁有i個node(1…i)的BST總共有幾種排法。
很明顯地，DP[0] = 1(空樹)且DP[1] = 1(只有一個node)，而當DP[2]的狀況，我們就可以分成以2與1為根的狀況，
自然DP[2]=2。這樣或許還看不出每個sub-problems之間的關係，但我們可以用DP[3]來找到其關聯性。
在DP[3]的case，依照DP[2]的經驗，因為我們有1,2和3三個node，我們分別用它們三個來當root。
首先，我們先用3來當root，而依照剛剛的特性，我們使用3當root，其左子樹所有node必定小於3，
其實也就是使用1與2兩個node來形成BST，那不就是DP[2]了呢？而右子樹因為沒有大於3的node，就是DP[0] (空樹)了，
所以在3為root的狀況排列組合就是DP[2] * DP[0] = 2。
我們再來看另一個1為root的狀況，同理，其左子樹為空樹，而其右子樹就可以等化成用2,3來形成BST，
但因為右子樹的BST並沒有額外的限制，因此用1,2或者2,3基本上都是一樣的意思因此在1為root的排列組合就是DP[0]*DP[2] = 2。
而一樣的道理，在2為root的情況就是DP[1] * DP[1] = 1了，三者加總的結果就是題目範例的結果5，下圖整理了DP[3]排列方式：
     */
    public int numTrees(int n) {

        int[] res = new int[n+1];
        res[0] = res[1] = 1;

        for(int i = 2; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                res[i] += res[j - 1] * res[i-j];
            }
        }

        return res[n];


    }
}
