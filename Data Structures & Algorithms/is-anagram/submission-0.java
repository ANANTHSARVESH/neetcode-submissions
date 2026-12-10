class Solution {
    public boolean isAnagram(String s, String t) {
        int[] arr = new int[26];
        int len1 = s.length();
        int len2 = t.length();
        if(len1 != len2) {
            return false;
        }
        for(int i = 0; i < len1; i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            arr[ch1 - 'a'] = arr[ch1 - 'a'] + 1;
            arr[ch2 - 'a'] = arr[ch2 - 'a'] - 1;
        }

        for(int i = 0; i < len1; i++) {
            char ch1 = s.charAt(i);
            if(arr[ch1 - 'a'] != 0) {
                return false;
            }
        }
        return true;
    }
}
