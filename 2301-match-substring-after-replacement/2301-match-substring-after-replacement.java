class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];
        for (char[] m : mappings) {
            allowed[m[0]][m[1]] = true;
        }
        
        int m = s.length(), n = sub.length();
        for (int i = 0; i <= m - n; ++i) {
            boolean ok = true;
            for (int j = 0; j < n; ++j) {
                char a = s.charAt(i + j), b = sub.charAt(j);
                if (a != b && !allowed[b][a]) {
                    ok = false;
                    break;
                }
            }
            if (ok) return true;
        }
        return false;
    }
}
