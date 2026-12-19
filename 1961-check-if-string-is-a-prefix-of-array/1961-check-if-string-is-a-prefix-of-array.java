class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // If the built string matches s, return true immediately
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            
            // If it exceeds the length of s without matching, it cannot be a prefix
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}
