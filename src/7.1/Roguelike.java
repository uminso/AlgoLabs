public class Roguelike {

    static class Result {
        long coins;
        String path;

        Result(long coins, String path) {
            this.coins = coins;
            this.path = path;
        }
    }

    public static Result solve(long[][] a) {

        int n = a.length;
        int m = a[0].length;

        long[][] dp = new long[n][m];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {

                if (i == 0 && j == 0) {
                    dp[i][j] = a[i][j];
                }
                else if (i == 0) {
                    dp[i][j] = dp[i][j - 1] + a[i][j]; // первая строка можно прийти только слева
                }
                else if (j == 0) {
                    dp[i][j] = dp[i - 1][j] + a[i][j]; // первый столбец можно прийти только сверху
                }
                else {
                    dp[i][j] = Math.max(
                            dp[i - 1][j],
                            dp[i][j - 1]
                    ) + a[i][j];
                }
            }
        }

        StringBuilder path = new StringBuilder();

        int i = n - 1;
        int j = m - 1;

        while (i > 0 || j > 0) {

            if (i == 0) {
                path.append('R');
                j--;
            }
            else if (j == 0) {
                path.append('D');
                i--;
            }
            else if (dp[i - 1][j] >= dp[i][j - 1]) {
                path.append('D');
                i--;
            }
            else {
                path.append('R');
                j--;
            }
        }

        path.reverse();

        return new Result(dp[n - 1][m - 1], path.toString());
    }
}
