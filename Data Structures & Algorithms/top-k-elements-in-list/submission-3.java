class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        ArrayList<int[]> arr = new ArrayList<>();
        for(Map.Entry<Integer, Integer> value : map.entrySet()) {
            arr.add(new int[] {value.getValue(), value.getKey()});
        }
        arr.sort((a, b) -> b[0] - a[0]);
        int[] ans = new int[k];
        int count = 0;
        for(int i = 0; i < k; i++) {
            ans[i] = arr.get(i)[1];
        }
        return ans;
    }
}
