class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int s : nums) {
            set.add(s);
        }
        int max = 0;
        for(int num : set) {
            
            if(!set.contains(num - 1)) {
                int currNum = num;
                int currStreak = 1;
                while(set.contains(currNum + 1)) {
                    currNum++;
                    currStreak++;
                }
                max = Math.max(max, currStreak);
            }
            
        }
        return max;
    }
}
