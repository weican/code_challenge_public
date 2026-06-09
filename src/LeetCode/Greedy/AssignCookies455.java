package LeetCode.Greedy;

import java.util.Arrays;

public class AssignCookies455 {
    public int findContentChildren(int[] children, int[] cookies) {

        /*

        Assume you are an awesome parent and want to give your children some cookies. But, you should give each child at most one cookie.
        Each child i has a greed factor gi, which is the minimum size of a cookie that the child will be content with; and each cookie j has a size sj.
        If sj >= gi, we can assign the cookie j to the child i, and the child i will be content.
        Your goal is to maximize the number of your content children and output the maximum number.

Note:
You may assume the greed factor is always positive.
You cannot assign more than one cookie to one child.

Example 1:
Input: [1,2,3], [1,1]

Output: 1

Explanation: You have 3 children and 2 cookies. The greed factors of 3 children are 1, 2, 3.
And even though you have 2 cookies, since their size is both 1, you could only make the child whose greed factor is 1 content.
You need to output 1.
Example 2:
Input: [1,2], [1,2,3]

Output: 2

Explanation: You have 2 children and 3 cookies. The greed factors of 2 children are 1, 2.
You have 3 cookies and their sizes are big enough to gratify all of the children,
You need to output 2.

        这乍看之下有点复杂，涉及到一个类似最优分配的问题，但其实是简化了的，因为每个小孩最多只能给一块饼干，只用考虑尽量给的小孩多就可以了。

        简单地说就是看每个小孩有没有剩下的饼干能满足他，有就给他，没有就过，但是为了给的尽量多，所以大饼干尽量给更贪婪的小孩子，给每个小孩的饼干尽量维持刚好满足他就行了，
        不过如果实在只能找到大饼干给他那也行，反正最后只要求小孩数量，给谁都是给。

        我们先将饼干尺寸和小孩需求都排个序，然后从小到大去遍历地给。在遍历过程中可以取个巧，两个排序后的数组都设一个标记，一起往后移，
        饼干大小不满足就移饼干的标记，看看后面的饼干能不能满足他，只有满足了才移小孩的标记，因为如果这个小孩都不能满足，后面更贪婪的小孩更加满足不了。
        循环的结束条件就是小孩或者饼干的标记二者有一个到了数组的尾部，就算停止。

         */

        Arrays.sort(children);
        Arrays.sort(cookies);

        int cookie = 0, child = 0;

        while( cookie < cookies.length && child < children.length) {
            if(cookies[cookie] >= children[child]) {
                cookie++;
                child++;
            } else cookie++;
        }

        return child;
    }
}
