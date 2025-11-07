package th.ac.kmutt.cpe.algorithm.nantakorn.lab8.jaothi;

import java.util.*;

public class Main {
    public static Result sloveKnapscak(int[] times, int[] values, int T) {
        int n = times.length;
        long[][] dp = new long[n + 1][T + 1];
        boolean[][] take = new boolean[n + 1][T + 1];

        for (int i = 1; i <= n; i++) {
            int wt = times[i - 1];
            int val = values[i - 1];
            for (int t = 0; t <= T; t++) {
                dp[i][t] = dp[i - 1][t];
                take[i][t] = false;
                if (t >= wt) {
                    long cand = dp[i - 1][t - wt] + val;
                    if (cand > dp[i][t]) {
                        dp[i][t] = cand;
                        take[i][t] = true;
                    }
                }
            }
        }

        List<Integer> selectedItem = new ArrayList<>();
        int rem = T;
        for (int i = n; i >= 1; i--) {
            if (rem >= 0 && take[i][rem]) {
                selectedItem.add(i - 1);
                rem -= times[i - 1];
            }
        }
        Collections.reverse(selectedItem);

        return new Result(dp[n][T], selectedItem);
    }

    public static class Result {
        public final long maxValue;
        public final List<Integer> chosenIndices;
        public Result(long maxValue, List<Integer> chosenIndices) {
            this.maxValue = maxValue;
            this.chosenIndices = chosenIndices;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int T = sc.nextInt();

        int[] times = new int[n];
        int[] values = new int[n];

        for (int i = 0; i < n; i++) {
            times[i] = sc.nextInt();
            values[i] = sc.nextInt();
        }

        Result result = sloveKnapscak(times, values, T);
        System.out.println(result.maxValue);

        sc.close();
    }
}
