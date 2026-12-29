class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = (int) Math.max(0L, (long) i - lights[i]);
                int right = (int) Math.min((long) n - 1, (long) i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int[] coverage = new int[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            coverage[i] = active;
        }

        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (coverage[i] > 0) {
                i++;
            } else {
                addedBulbs++;
                i += 3;
            }
        }

        return addedBulbs;
    }
}
