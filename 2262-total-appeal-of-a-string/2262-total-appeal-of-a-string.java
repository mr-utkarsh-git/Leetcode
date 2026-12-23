
class Solution {
    public long appealSum(String s) {
        int n = s.length();

        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int index = s.charAt(i) - 'a';

            ans += (long) (i - last[index]) * (n - i);

            last[index] = i;
        }

        return ans;
    }
}
