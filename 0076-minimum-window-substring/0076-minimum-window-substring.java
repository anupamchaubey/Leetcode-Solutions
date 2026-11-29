class Solution {
    public String minWindow(String s, String t) {
        int[] freq = new int[123];
        for (char ch : t.toCharArray()) {
            freq[ch]--;
        }
        int cnt = t.length();
        int n = s.length();

        int minimumWindow = Integer.MAX_VALUE;
        int st = -1, en = -1;
        int l = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (freq[ch] < 0) {
                cnt--;
            }
            freq[ch]++;

            while (cnt == 0) {
                if (i - l + 1 < minimumWindow) {
                    minimumWindow = i - l + 1;
                    st = l;
                    en = i + 1;
                }
                freq[s.charAt(l)]--;
                if (freq[s.charAt(l)] < 0)
                    cnt++;
                l++;
            }
        }
        if (st == -1)
            return "";
        return s.substring(st, en);
    }
}