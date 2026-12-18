package codingTest.LeetCode;

public class no72 {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        // word1의 앞 i글자를 모두 삭제
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        // 빈 문자열에 word2의 앞 j글자를 모두 삽입
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    int delete = dp[i - 1][j] + 1;
                    int insert = dp[i][j - 1] + 1;
                    int replace = dp[i - 1][j - 1] + 1;

                    dp[i][j] = Math.min(replace, Math.min(delete, insert));
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println(new no72().minDistance("horse", "ros")); // 3
    }
}
