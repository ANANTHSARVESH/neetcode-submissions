class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min = 0, max = 0;
        for(int w : weights) {
            max += w;
            min = Math.max(min, w);
        }

        while(min < max) {
            int mid = min + (max - min) / 2;
            if(capacity(weights, days, mid)) {
                max = mid;
            }
            else {
                min = mid + 1;
            } 
        }
        return min;
    }
    public boolean capacity(int[] weights, int days, int capacity) {
        int currLoad = 0;
        int currDay = 1;

        for(int w : weights) {
            if(currLoad + w > capacity) {
                currDay++;
                currLoad = 0;
            }
            currLoad += w; 
            if(currDay > days) {
                return false;
            }   
        }
        
        return true;
    }
}