class Solution {
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        java.util.Arrays.sort(cnt);
        int ans = 0;
        for (int i = 0; i + k < 26; i++) {
            ans += cnt[i];
        }
        return ans;
    }
}
