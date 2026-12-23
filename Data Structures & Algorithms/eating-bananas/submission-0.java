class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min = 1;
        int max = 0;

        for (int bananas : piles) {
            max = Math.max(max, bananas);
        }

        while (min < max) {
            int rate = min + (max - min) / 2;   // recalculated each time

            long time = 0;
            for (int bananas : piles) {
                time += Math.ceilDiv(bananas, rate);
            }

            if (time <= h) {
                max = rate;       // works, try slower
            } else {
                min = rate + 1;   // too slow, go faster
            }
        }

        return min;
    }
}