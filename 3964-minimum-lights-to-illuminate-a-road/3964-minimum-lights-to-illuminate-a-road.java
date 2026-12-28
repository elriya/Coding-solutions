class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] maxRight = new int[n];
        for (int i = 0; i < n; i++) {
            maxRight[i] = -1;
        }

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                if (right > maxRight[left]) {
                    maxRight[left] = right;
                }
            }
        }

        int added = 0;
        int covered = -1;
        int bestExistingRight = -1;

        for (int i = 0; i < n; i++) {
            if (maxRight[i] > bestExistingRight) {
                bestExistingRight = maxRight[i];
            }
            if (i <= covered) {
                continue;
            }
            if (bestExistingRight >= i) {
                covered = bestExistingRight;
            } else {
                added++;
                covered = Math.min(n - 1, i + 2);
            }
        }

        return added;
    }
}