class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int[] covered = new int[n];
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            covered[i] = active > 0 ? 1 : 0;
        }

        int count = 0;
        int i = 0;

        while (i < n) {
            if (covered[i] == 1) {
                i++;
                continue;
            }

            // Place bulb as far right as possible
            int pos = Math.min(i + 1, n - 1);
            count++;

            // New bulb covers positions pos-1 to pos+1
            i = pos + 2;
        }

        return count;
    }
}
