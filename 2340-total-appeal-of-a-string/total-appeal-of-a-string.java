class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        long totalAppeal = 0;
        
        for (int i = 0; i < n; i++) { // Fixed: i < n instead of i < n - 1
            int charIdx = s.charAt(i) - 'a';
            long leftChoice = i - lastSeen[charIdx];
            long rightChoice = n - i; // Fixed: n - i instead of n - 1
            totalAppeal += leftChoice * rightChoice;
            lastSeen[charIdx] = i;
        }
        
        return totalAppeal;
    }
}
