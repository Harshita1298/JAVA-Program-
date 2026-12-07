class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (s[i] != 'H') continue;

            // Already fed by a bucket on the left
            if (i > 0 && s[i - 1] == 'B') continue;

            // Prefer bucket on the right
            if (i + 1 < n && s[i + 1] == '.') {
                s[i + 1] = 'B';
                buckets++;
            }
            // Otherwise place on the left
            else if (i > 0 && s[i - 1] == '.') {
                s[i - 1] = 'B';
                buckets++;
            }
            // Impossible to feed
            else {
                return -1;
            }
        }

        return buckets;
    }
}
