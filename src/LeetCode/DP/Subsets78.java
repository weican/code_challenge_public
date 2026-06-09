package LeetCode.DP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * DP 通常考題都是求最佳解，第n解或者是組合解，尤其是大問題可以被分解成小問題。每個大問題分解成小問題都是有關連性，並不是獨立的子問題。
 * DP 和Recursive 基本相同，主要不同地方是DP 會在進入recursive 之前檢查cache，假如之前做過就會return 之前的cache
 *
 *
 *
 */
public class Subsets78 {

    public List<List<Integer>>  subsets(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int num: nums) {
            list.add(num);
        }
      return getSubSets_recursive( list,0);
    }

    /**
     * Recursive pattern
     *
     * int cal2(int i, int n, int[] temp) {
     *         if(i > n) return 0;                            //終止條件
     *         if(i == n ) return 1;
     *
     *         if(temp[i] > 0)
     *             return temp[i];
     *
     *         temp[i] = cal2(i+1,n,temp) + cal2(i+2,n,temp);  // 進入Recursive
     *
     *         // do something code
     *         //如果是組合題，通常會有2 loops
     *
     *         return temp[i];
     *     }
     *
     *
     * @param set
     * @param index
     * @return ArrayList
     */
    public List<List<Integer>> getSubSets_recursive(List<Integer> set, Integer index) {
        List<List<Integer>> allsubsets;

        if(set.size() == index) { // Base case - add empty set, end conduction
            allsubsets = new ArrayList<>();
            allsubsets.add(new ArrayList<>());
            return allsubsets;
        }

        allsubsets = getSubSets_recursive(set, index + 1);
        int item = set.get(index);
        List<ArrayList<Integer>> moresubsets = new ArrayList<>();
        for(List<Integer> subset:  allsubsets) {  //iterator all set and add item to each set
            ArrayList<Integer> newSubSet = new ArrayList<>();
            newSubSet.addAll(subset);
            newSubSet.add(item);
            moresubsets.add(newSubSet);
        }
        allsubsets.addAll(moresubsets);
        return  allsubsets;

    }

    /**
     * No Recursive
     *
     *  改為Iterator 方法，原理是一樣的，主要都是把上一個array用loop 取出來，並且把value 加入到每個array
     *
     *
     * @param subsets
     * @param index
     * @return
     */
    ArrayList<ArrayList<Integer>>  getSubSets(List<Integer> subsets, int index) {
        ArrayList<ArrayList<Integer>> allset = new ArrayList<ArrayList<Integer>>();
        allset.add(new ArrayList<>());
        for(int i = 0; i < subsets.size(); i++) {  //1 2 3
            int len = allset.size();
            for(int j = 0; j < len; j++) {
                ArrayList<Integer> tmp = new ArrayList<>();
                tmp.addAll(allset.get(j));  //[] 1
                tmp.add(subsets.get(i));    // 2, 1,2
                allset.add(tmp);            // [] 1

            }

        }
        return allset;

    }



}
