package LeetCode.ArrayAndString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class KidsWithTheGreatestNumberOfCandies1431 {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        int max = Integer.MIN_VALUE;

        for(int i = 0; i < candies.length; i++) {
            max = Math.max(max, candies[i]);
        }

        List<Boolean> list = new ArrayList<>();

        for(int i = 0; i < candies.length; i++) {
            if(candies[i] + extraCandies >= max) {
                list.add(true);
            } else {
                list.add(false);
            }
        }

        return list;
    }

    public List<Boolean> kidsWithCandies2(int[] candies, int extraCandies) {
        int max = Arrays.stream(candies).max().getAsInt();

        return Arrays.stream(candies)
                .mapToObj(value -> (value + extraCandies >= max))
                .collect(Collectors.toList());
    }
}
