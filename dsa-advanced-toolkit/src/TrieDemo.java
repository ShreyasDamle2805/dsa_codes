import java.util.*;

public class TrieDemo {
    private static Scanner sc = new Scanner(System.in);

    public static void run() {
        Trie trie = new Trie();
        while (true) {
            System.out.println("\n--- Trie & Strings Module ---");
            System.out.println("1) Insert a word");
            System.out.println("2) Search a word");
            System.out.println("3) Prefix search");
            System.out.println("0) Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1:
                    System.out.print("Enter word to insert: ");
                    trie.insert(sc.nextLine().trim());
                    System.out.println("Word inserted.");
                    break;
                case 2:
                    System.out.print("Enter word to search: ");
                    boolean found = trie.search(sc.nextLine().trim());
                    System.out.println("Word " + (found ? "found" : "not found") + " in Trie.");
                    break;
                case 3:
                    System.out.print("Enter prefix to search: ");
                    boolean prefixFound = trie.startsWith(sc.nextLine().trim());
                    System.out.println("Prefix " + (prefixFound ? "exists" : "does not exist") + " in Trie.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ------------------- Trie Implementation -------------------
    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEndOfWord = false;
    }

    static class Trie {
        private TrieNode root = new TrieNode();

        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                node.children.putIfAbsent(c, new TrieNode());
                node = node.children.get(c);
            }
            node.isEndOfWord = true;
        }

        public boolean search(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                node = node.children.get(c);
                if (node == null) return false;
            }
            return node.isEndOfWord;
        }

        public boolean startsWith(String prefix) {
            TrieNode node = root;
            for (char c : prefix.toCharArray()) {
                node = node.children.get(c);
                if (node == null) return false;
            }
            return true;
        }
    }
}
