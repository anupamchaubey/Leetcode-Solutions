class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq = new int[26];
        for (char ch : s1.toCharArray()) {
            freq[ch - 'a']--;
        }
        int l = 0;
        for (int i = 0; i < s2.length(); i++) {
            freq[s2.charAt(i) - 'a']++;
            if (i - l + 1 < s1.length()) {
                continue;
            }
            boolean flag = true;
            for (int x : freq) {
                if (x != 0) {
                    flag = false;
                }
            }
            if (flag)
                return true;
            freq[s2.charAt(l) - 'a']--;
            l++;
        }
        return false;
    }
}