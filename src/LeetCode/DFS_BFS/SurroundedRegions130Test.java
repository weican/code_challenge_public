package LeetCode.DFS_BFS;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class SurroundedRegions130Test {

    @Test
    public void solve() {
        SurroundedRegions130 surroundedRegions130 = new SurroundedRegions130();

        char[][] arr = {
                {'X','X','X','X'},
                {'X','O','O','X'},
                {'X','X','O','X'},
                {'X','O','X','X'}};

        surroundedRegions130.solve(arr);
        System.out.println(Arrays.toString(arr[0]));
        System.out.println(Arrays.toString(arr[1]));
        System.out.println(Arrays.toString(arr[2]));
        System.out.println(Arrays.toString(arr[3]));
    }
}