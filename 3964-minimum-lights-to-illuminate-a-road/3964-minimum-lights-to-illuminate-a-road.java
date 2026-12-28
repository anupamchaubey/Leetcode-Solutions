class Solution {
    public int minLights(int[] lights) {

        int[] bulbs = new int[lights.length];

        for (int i = 0; i < lights.length; i++) {
            if (lights[i] > 0) {
                int len = Math.max(0, i - lights[i]);
                bulbs[len] += 1;
                len = Math.min(lights.length, i + lights[i]+1);
                if (len < lights.length)
                    bulbs[len] -= 1;
            }
        }
        for (int i = 1; i < bulbs.length; i++) {
            bulbs[i] += bulbs[i - 1];
        }
        int ans = 0;
        int c = 0;
        for (int i = 0; i < bulbs.length; i++) {
            if (bulbs[i] == 0)
                c++;
            else {
                ans += (c + 2) / 3;
                c = 0;
            }
        }
        if (c > 0) {
            ans += (c + 2) / 3;
            c = 0;
        }
        return ans;
    }
}