class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min = 1, max = 0;
        for(int pile : piles) {
            max = Math.max(max, pile);
        }

        while(min < max) {
            int mid = min + (max - min) / 2;
            if(minPossible(piles, h, mid)){
                max = mid;
            }
            else {
                min = mid + 1;
            }
        }
        return min;
    }
    public boolean minPossible(int[] piles, int hours, int capacity) {
        int hour = 0;

        for(int pile : piles) {
            hour += (long)Math.ceil((double) pile / capacity);  

            if(hour > hours) {
                return false;
            }
        }

        return hour <= hours;
    }
}
