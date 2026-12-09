class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];
        for (char[] map : mappings) {
            allowed[map[0]][map[1]] = true;
        }

        char[] sArr = s.toCharArray();
        char[] subArr = sub.toCharArray();
        int n = sArr.length;
        int m = subArr.length;

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char a = subArr[j];
                char b = sArr[i + j];
                if (a != b && !allowed[a][b]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}