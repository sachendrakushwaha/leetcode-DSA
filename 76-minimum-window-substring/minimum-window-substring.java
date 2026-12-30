class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        int[] count = new int[128];
        for (char c : t.toCharArray()) {
            count[c]++;
        }

        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;
        int required = t.length();

        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            if (count[rightChar] > 0) {
                required--;
            }
            count[rightChar]--;

            while (required == 0) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minStart = left;
                }

                char leftChar = s.charAt(left);
                count[leftChar]++;
                if (count[leftChar] > 0) {
                    required++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}
