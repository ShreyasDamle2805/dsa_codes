import java.util.*;

public class DPExamples {
    private static Scanner sc = new Scanner(System.in);

    public static void run() {
        while (true) {
            System.out.println("\n--- Dynamic Programming Module ---");
            System.out.println("1) 0/1 Knapsack");
            System.out.println("2) Longest Increasing Subsequence (LIS)");
            System.out.println("3) Coin Change (minimum coins)");
            System.out.println("0) Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1: knapsack(); break;
                case 2: lis(); break;
                case 3: coinChange(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ------------------- 0/1 Knapsack -------------------
    private static void knapsack() {
        System.out.print("Enter number of items: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        int[] weights = new int[n];
        int[] values = new int[n];

        System.out.println("Enter weights separated by space:");
        String[] wParts = sc.nextLine().trim().split("\\s+");
        for (int i = 0; i < n; i++) weights[i] = Integer.parseInt(wParts[i]);

        System.out.println("Enter values separated by space:");
        String[] vParts = sc.nextLine().trim().split("\\s+");
        for (int i = 0; i < n; i++) values[i] = Integer.parseInt(vParts[i]);

        System.out.print("Enter maximum capacity: ");
        int W = Integer.parseInt(sc.nextLine().trim());

        int maxVal = knapsackDP(weights, values, W);
        System.out.println("Maximum value achievable: " + maxVal);
    }

    private static int knapsackDP(int[] w, int[] v, int W) {
        int n = w.length;
        int[][] dp = new int[n+1][W+1];
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= W; j++) {
                if (w[i-1] <= j) dp[i][j] = Math.max(dp[i-1][j], v[i-1] + dp[i-1][j - w[i-1]]);
                else dp[i][j] = dp[i-1][j];
            }
        }
        return dp[n][W];
    }

    // ------------------- Longest Increasing Subsequence -------------------
    private static void lis() {
        System.out.print("Enter integers separated by space: ");
        String[] parts = sc.nextLine().trim().split("\\s+");
        int[] arr = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();
        int length = lisDP(arr);
        System.out.println("Length of Longest Increasing Subsequence: " + length);
    }

    private static int lisDP(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < n; i++)
            for (int j = 0; j < i; j++)
                if (arr[i] > arr[j]) dp[i] = Math.max(dp[i], dp[j] + 1);
        return Arrays.stream(dp).max().orElse(0);
    }

    // ------------------- Coin Change (minimum coins) -------------------
    private static void coinChange() {
        System.out.print("Enter coin denominations separated by space: ");
        String[] parts = sc.nextLine().trim().split("\\s+");
        int[] coins = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();

        System.out.print("Enter target amount: ");
        int amount = Integer.parseInt(sc.nextLine().trim());

        int res = coinChangeDP(coins, amount);
        if (res == Integer.MAX_VALUE) System.out.println("No solution possible");
        else System.out.println("Minimum coins needed: " + res);
    }

    private static int coinChangeDP(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0 && dp[i - coin] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount];
    }
}
