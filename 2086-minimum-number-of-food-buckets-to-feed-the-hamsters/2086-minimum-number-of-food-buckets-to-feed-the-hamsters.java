class Solution {
    public int minimumBuckets(String hamsters) {

        int n = hamsters.length();
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (hamsters.charAt(i) != 'H') {
                continue;
            }

            // Already fed by left bucket
            if (i > 0 && hamsters.charAt(i - 1) == 'B') {
                continue;
            }

            // Place bucket on right
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                count++;
                // Mark bucket
                hamsters = hamsters.substring(0, i + 1)
                        + "B" + hamsters.substring(i + 2);
            }

            // Place bucket on left
            else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                count++;
                hamsters = hamsters.substring(0, i - 1)
                        + "B" + hamsters.substring(i);
            }

            else {
                return -1;
            }
        }

        return count;
    }
}