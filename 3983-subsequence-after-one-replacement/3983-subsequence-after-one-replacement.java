class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] earliest = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                earliest[i] = j;
                j++;
            } else {
                earliest[i] = -1;
            }
        }

        if (earliest[n - 1] != -1) {
            return true;
        }

        int[] latest = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                latest[i] = j;
                j--;
            } else {
                latest[i] = -1;
            }
        }

        for (int k = 0; k < n; k++) {
            int leftEnd = (k == 0) ? -1 : earliest[k - 1];
            if (k > 0 && leftEnd == -1) {
                continue;
            }

            int rightStart = (k == n - 1) ? m : latest[k + 1];
            if (k < n - 1 && rightStart == -1) {
                continue;
            }

            if (leftEnd + 1 <= rightStart - 1) {
                return true;
            }
        }

        return false;
    }
}