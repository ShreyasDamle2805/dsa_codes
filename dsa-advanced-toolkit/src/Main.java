import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1: HashingDemo.run(); break;
                case 2: RecursionDemo.run(); break;
                case 3: DPExamples.run(); break;
                case 4: GraphAdvanced.run(); break;
                case 5: TrieDemo.run(); break;
                case 6: HeapDemo.run(); break;
                case 0: System.out.println("Exiting. Goodbye!"); System.exit(0);
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== DSA Advanced Toolkit ===");
        System.out.println("1) Hashing problems");
        System.out.println("2) Recursion & Backtracking");
        System.out.println("3) Dynamic Programming (DP) examples");
        System.out.println("4) Advanced Graph algorithms");
        System.out.println("5) Strings & Trie");
        System.out.println("6) Heap / PriorityQueue");
        System.out.println("0) Exit");
        System.out.print("Choose an option: ");
    }
}
