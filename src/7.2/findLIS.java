public class findLIS {

    static class Result {
        int length;
        int[] sequence;

        Result(int length, int[] sequence) {
            this.length = length;
            this.sequence = sequence;
        }
    }

    public static Result findLIS(int[] a) {

        int n = a.length;

        int[] dp = new int[n]; // длины наибольшей возрастающей подпоследовательности
        int[] prev = new int[n]; // индексы предыдущих элементов

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            prev[i] = -1;
        }

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (a[j] < a[i] && dp[j] + 1 > dp[i]) {

                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
        }

        int maxLength = 0;
        int bestIndex = -1;

        for (int i = 0; i < n; i++) {

            if (dp[i] > maxLength) {
                maxLength = dp[i];
                bestIndex = i;
            }
        }

        int[] answer = new int[maxLength];

        int current = bestIndex;

        for (int i = maxLength - 1; i >= 0; i--) {

            answer[i] = a[current];
            current = prev[current];
        }

        return new Result(maxLength, answer);
    }
}
