class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int count = 0;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = n - 1; i >= 0; i--) {
            if(!arr.contains(nums[i]) && count < k) {
                arr.add(nums[i]);
                count++;
            }
        }
        int[] ans = new int[arr.size()];
        for(int i = 0; i < ans.length; i++) {
            ans[i] = arr.get(i);
        }

        return ans;
    }
}
