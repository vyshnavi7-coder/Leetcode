class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        int a = 0;
        int b = 0;
        
        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);
            int nextB = b;
            if (b < n && ch == s.charAt(b)) {
                nextB = b + 1;
            }
            b = Math.max(a + 1, nextB);
            
            if (a < n && ch == s.charAt(a)) {
                a++;
            }
        }
        
        return b >= n;
    }
}
