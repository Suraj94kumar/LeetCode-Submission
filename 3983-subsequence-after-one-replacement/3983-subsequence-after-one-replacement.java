class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        if (n > t.length()) {
            return false;
        }

        int exact = 0;
        int changed = 0;

        for (char c : t.toCharArray()) {

            if (changed < n && s.charAt(changed) == c) {
                changed++;
            }

            changed = Math.max(changed, exact + 1);

            if (exact < n && s.charAt(exact) == c) {
                exact++;
            }

            if (changed == n || exact == n) {
                return true;
            }
        }

        return false;
    }
}