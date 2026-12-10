class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        ArrayList<Integer> arr = new ArrayList<>();
        for(Map.Entry<Integer, Integer> value : map.entrySet()) {
            arr.add(value);  
        }
        Collections.sort(arr);
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for(int i = 0; i < arr.size(); i++) {
            set.add(arr.get(i));
        }
        int[] ans = new int[k];
        int count = 0;
        for(int s : set) {
            if(count < k)
            ans[count] = s;
        }
        return ans;
    }
}
