class Solution {
    public boolean isMatch(String s, String p) {
        int i = 0; // pointer for s
        int j = 0; // pointer for p
        int starIdx = -1; // last '*' index in p
        int matchIdx = 0; // position in s matched by that '*'

        while (i < s.length()) {
            // Direct character match or '?' wildcard
            if (j < p.length() && (p.charAt(j) == '?' || p.charAt(j) == s.charAt(i))) {
                i++;
                j++;
            }
            // Record '*' position and try matching 0 characters first
            else if (j < p.length() && p.charAt(j) == '*') {
                starIdx = j;
                matchIdx = i;
                j++;
            }
            // Mismatch, but we saw a '*' earlier: backtrack and let '*' consume one more char from s
            else if (starIdx != -1) {
                j = starIdx + 1;
                matchIdx++;
                i = matchIdx;
            }
            // Mismatch with no prior '*' to fall back on
            else {
                return false;
            }
        }

        // Consume any trailing '*' characters in pattern p
        while (j < p.length() && p.charAt(j) == '*') {
            j++;
        }

        return j == p.length();
    }
}