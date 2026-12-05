class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();

        for (char c : s.toCharArray()) {

            if (ans.length() > 0) {
                char last = ans.charAt(ans.length() - 1);

                int diff = Math.abs(c - last);

                if (diff == 1 || diff == 25) {
                    ans.deleteCharAt(ans.length() - 1);
                    continue;
                }
            }

            ans.append(c);
        }

        return ans.toString();
    }
}