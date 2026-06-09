package LeetCode.ArrayAndString;

public class FairCandySwap888 {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int[] res = new int[2];
        int aliceSum = 0;
        for(int i = 0; i < aliceSizes.length; i++) {
            aliceSum += aliceSizes[i];
        }
        int bobSum = 0;
        for(int i = 0; i < bobSizes.length; i++) {
            bobSum += bobSizes[i];
        }
        System.out.println(aliceSum + "," + bobSum);

        for(int i = 0; i < aliceSizes.length; i++) {

            for(int j = 0; j < bobSizes.length; j++) {
                int currBob = bobSum - bobSizes[j] + aliceSizes[i];
                int currAlice = aliceSum - aliceSizes[i] + bobSizes[j];
                if(currAlice == currBob) {
                    res[0] = aliceSizes[i];
                    res[1] = bobSizes[j];
                    return res;
                }

            }
        }

        return null;
    }

    public int[] fairCandySwap1(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0;
        int sumB = 0;

        for(int i = 0; i < aliceSizes.length; i++) {
            sumA += aliceSizes[i];
        }

        for(int i = 0; i < bobSizes.length; i++) {
            sumB += bobSizes[i];
        }

        int diff = (sumA - sumB) /2;

        for(int i = 0; i < aliceSizes.length; i++) {
            for(int j = 0; j < bobSizes.length; j++) {

                if(aliceSizes[i] - bobSizes[j] == diff) {
                    return new int[] {aliceSizes[i], bobSizes[j]};
                }
            }
        }


        return null;
    }
}
