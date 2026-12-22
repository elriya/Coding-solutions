import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int toRemove = distinct - k;
        int deletions = 0;

        for (int count : freq) {
            if (count > 0) {
                deletions += count;
                toRemove--;
                if (toRemove == 0) {
                    break;
                }
            }
        }

        return deletions;
    }
}