package LeetCode.ArrayAndString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts1465 {
    public int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {

        Arrays.sort(horizontalCuts);
        Arrays.sort(verticalCuts);

        int maxHor = 0;
        int maxVert = 0;
        int maxSize = 0;

        maxHor =  horizontalCuts[0];


        for(int i = 1; i < horizontalCuts.length; i++) {
            maxHor = Math.max(maxHor, horizontalCuts[i] - horizontalCuts[i-1]);
        }

        maxHor = Math.max(maxHor, h - horizontalCuts[horizontalCuts.length-1]);


        maxVert = verticalCuts[0];

        for(int i = 1; i < verticalCuts.length; i++) {
            maxVert = Math.max(maxVert, verticalCuts[i] - verticalCuts[i-1]);
        }

        maxVert = Math.max(maxVert, w - verticalCuts[verticalCuts.length-1]);

        return maxHor * maxVert;
    }

    public int maxArea2(int h, int w, int[] horizontalCuts, int[] verticalCuts) {

        Arrays.sort(horizontalCuts);
        Arrays.sort(verticalCuts);
        Integer maxHor = horizontalCuts[0];
        Integer maxVert = verticalCuts[0];

        Integer maxSize = maxHor * maxVert;

        for(int i = 1; i < verticalCuts.length; i++ ) {
            maxVert = verticalCuts[i] - verticalCuts[i-1];

            for(int j = 1; j < horizontalCuts.length; j++) {

                maxHor = horizontalCuts[j] - horizontalCuts[j-1];

                maxSize = Math.max(maxHor * maxVert, maxSize);
            }

        }

        maxVert = w - verticalCuts[verticalCuts.length-1];
        maxSize = Math.max(maxHor * maxVert, maxSize);

        maxHor = h - horizontalCuts[horizontalCuts.length-1];
        maxSize = Math.max(maxHor * maxVert, maxSize);

        return maxSize;
    }
}
