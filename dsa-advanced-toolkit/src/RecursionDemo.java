import java.util.*;

public class RecursionDemo {
    private static Scanner sc = new Scanner(System.in);

    public static void run() {
        while (true) {
            System.out.println("\n--- Recursion & Backtracking Module ---");
            System.out.println("1) Generate Subsets");
            System.out.println("2) Generate Permutations");
            System.out.println("3) N-Queens");
            System.out.println("0) Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1: generateSubsets(); break;
                case 2: generatePermutations(); break;
                case 3: solveNQueens(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ------------------- Subsets -------------------
    private static void generateSubsets() {
        System.out.print("Enter integers separated by space: ");
        String[] parts = sc.nextLine().trim().split("\\s+");
        int[] arr = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();
        List<List<Integer>> res = new ArrayList<>();
        backtrackSubsets(arr, 0, new ArrayList<>(), res);
        System.out.println("All subsets:");
        for (List<Integer> subset : res) System.out.println(subset);
    }

    private static void backtrackSubsets(int[] arr, int index, List<Integer> path, List<List<Integer>> res) {
        res.add(new ArrayList<>(path));
        for (int i = index; i < arr.length; i++) {
            path.add(arr[i]);
            backtrackSubsets(arr, i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    // ------------------- Permutations -------------------
    private static void generatePermutations() {
        System.out.print("Enter integers separated by space: ");
        String[] parts = sc.nextLine().trim().split("\\s+");
        int[] arr = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();
        List<List<Integer>> res = new ArrayList<>();
        boolean[] used = new boolean[arr.length];
        backtrackPermutations(arr, new ArrayList<>(), used, res);
        System.out.println("All permutations:");
        for (List<Integer> perm : res) System.out.println(perm);
    }

    private static void backtrackPermutations(int[] arr, List<Integer> path, boolean[] used, List<List<Integer>> res) {
        if (path.size() == arr.length) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.add(arr[i]);
            backtrackPermutations(arr, path, used, res);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    // ------------------- N-Queens -------------------
    private static void solveNQueens() {
        System.out.print("Enter N for N-Queens (e.g., 4): ");
        int n = Integer.parseInt(sc.nextLine().trim());
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        backtrackNQueens(board, 0, res);
        System.out.println("All solutions:");
        for (List<String> sol : res) {
            sol.forEach(System.out::println);
            System.out.println();
        }
    }

    private static void backtrackNQueens(char[][] board, int row, List<List<String>> res) {
        int n = board.length;
        if (row == n) {
            List<String> sol = new ArrayList<>();
            for (char[] r : board) sol.add(new String(r));
            res.add(sol);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (!isSafe(board, row, col)) continue;
            board[row][col] = 'Q';
            backtrackNQueens(board, row + 1, res);
            board[row][col] = '.';
        }
    }

    private static boolean isSafe(char[][] board, int row, int col) {
        int n = board.length;
        for (int i = 0; i < row; i++) if (board[i][col] == 'Q') return false;
        for (int i = row-1, j = col-1; i>=0 && j>=0; i--, j--) if (board[i][j] == 'Q') return false;
        for (int i = row-1, j = col+1; i>=0 && j<n; i--, j++) if (board[i][j] == 'Q') return false;
        return true;
    }
}
