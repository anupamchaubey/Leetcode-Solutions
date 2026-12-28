class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character, List<Integer>> hm2 = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch2 = t.charAt(i);
            hm2.putIfAbsent(ch2, new ArrayList<>());
            hm2.get(ch2).add(i);
        }
        long ans = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            int x = hm2.get(ch).get(hm2.get(ch).size() - 1);
            ans += Math.abs(x - i);
            hm2.get(ch).remove(hm2.get(ch).size() - 1);
        }
        return ans;
    }
}