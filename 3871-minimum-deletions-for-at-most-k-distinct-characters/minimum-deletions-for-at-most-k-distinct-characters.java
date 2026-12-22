import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;
        for (char c : s.toCharArray()) {
            if (freq[c - 'a'] == 0) {
                distinct++;
            }
            freq[c - 'a']++;
        }
        if (distinct <= k) {
            return 0;
        }
        Arrays.sort(freq);
        int deletions = 0;
        int toRemove = distinct - k; // Fixed: subtract k instead of 0
        int startIndex = 26 - distinct;
        for (int i = 0; i < toRemove; i++) {
            deletions += freq[startIndex + i];
        }
        return deletions;
    }
}
