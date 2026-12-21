class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        // diff ranges from -999 to +999, offset by 1000
        this.memo = new Boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: Current character in s1 is a digit (up to 3 consecutive digits)
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: Current character in s2 is a digit (up to 3 consecutive digits)
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 3: Both pointers are at letters (or end of string)
        if (diff > 0) {
            // s1 still has skipped characters to absorb a letter from s2
            if (j < m && dfs(i, j + 1, diff - 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else if (diff < 0) {
            // s2 still has skipped characters to absorb a letter from s1
            if (i < n && dfs(i + 1, j, diff + 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else {
            // diff == 0: Both must have matching letters
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}
