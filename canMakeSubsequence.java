class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n + 1];
        left[0] = -1;

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m;
                for (int k = i + 1; k < n; k++) {
                    left[k + 1] = m;
                }
                break;
            }

            left[i + 1] = j;
            j++;
        }

        // already a subsequence
        if (left[n] != m) return true;

        int[] right = new int[n + 1];
        right[n] = m;

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
                for (int k = i - 1; k >= 0; k--) {
                    right[k] = -1;
                }
                break;
            }

            right[i] = j;
            j--;
        }

        for (int i = 0; i < n; i++) {
            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
