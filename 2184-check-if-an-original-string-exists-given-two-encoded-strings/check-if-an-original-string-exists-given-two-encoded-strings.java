class Solution {
    private static final int OFFSET = 1000;
    private char[] c1;
    private char[] c2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        c1 = s1.toCharArray();
        c2 = s2.toCharArray();
        memo = new Boolean[c1.length + 1][c2.length + 1][2 * OFFSET + 1];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == c1.length && j == c2.length) {
            return diff == 0;
        }

        if (memo[i][j][diff + OFFSET] != null) {
            return memo[i][j][diff + OFFSET];
        }

        boolean res = false;

        if (i < c1.length && Character.isDigit(c1[i]) && diff <= 0) {
            int val = 0;
            for (int k = i; k < c1.length && Character.isDigit(c1[k]); k++) {
                val = val * 10 + (c1[k] - '0');
                if (dfs(k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        } else if (j < c2.length && Character.isDigit(c2[j]) && diff >= 0) {
            int val = 0;
            for (int k = j; k < c2.length && Character.isDigit(c2[k]); k++) {
                val = val * 10 + (c2[k] - '0');
                if (dfs(i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        } else if (diff > 0 && j < c2.length && !Character.isDigit(c2[j])) {
            res = dfs(i, j + 1, diff - 1);
        } else if (diff < 0 && i < c1.length && !Character.isDigit(c1[i])) {
            res = dfs(i + 1, j, diff + 1);
        } else if (diff == 0 && i < c1.length && j < c2.length && c1[i] == c2[j]) {
            res = dfs(i + 1, j + 1, 0);
        }

        memo[i][j][diff + OFFSET] = res;
        return res;
    }
}
