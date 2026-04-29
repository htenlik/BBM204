import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MaxScrollsDP {
    private ArrayList<ArrayList<Integer>> safesDiscovered = new ArrayList<>();
    // Input format will be the same as following:
    // Number of safes
    // [Complexity,Scroll] Pair
    // [Complexity,Scroll] Pair
    // .
    // .
    // .
    // [Complexity,Scroll] Pair
    // See example provided below:
    // 3
    // [5,10]
    // [10,10]
    // [5,20]

    public MaxScrollsDP(ArrayList<ArrayList<Integer>> safesDiscovered) {
        this.safesDiscovered = safesDiscovered;
    }

    public ArrayList<ArrayList<Integer>> getSafesDiscovered() {
        return safesDiscovered;
    }

    public OptimalScrollSolution optimalSafeOpeningAlgorithm() {
        int T = safesDiscovered.size();
        int maxKnowledge = T * 5;


        int[][] dp = new int[T + 1][maxKnowledge + 1];

        for (int i = 0; i <= T; i++) {
            for (int k = 0; k <= maxKnowledge; k++) {
                dp[i][k] = -1;
            }
        }
        dp[0][0] = 0;

        for (int i = 0; i < T; i++) {
            for (int k = 0; k <= maxKnowledge; k++) {
                if (dp[i][k] == -1) continue;

                if (k + 5 <= maxKnowledge) {
                    dp[i + 1][k + 5] = Math.max(dp[i + 1][k + 5], dp[i][k]);
                }

                int complexity = safesDiscovered.get(i).get(0);
                int scrolls = safesDiscovered.get(i).get(1);
                if (k >= complexity) {
                    dp[i + 1][k - complexity] = Math.max(dp[i + 1][k - complexity], dp[i][k] + scrolls);
                }

                dp[i + 1][k] = Math.max(dp[i + 1][k], dp[i][k]);
            }
        }

        int maxScrolls = 0;
        for (int k = 0; k <= maxKnowledge; k++) {
            maxScrolls = Math.max(maxScrolls, dp[T][k]);
        }

        return new OptimalScrollSolution(safesDiscovered, maxScrolls);
    }
}
