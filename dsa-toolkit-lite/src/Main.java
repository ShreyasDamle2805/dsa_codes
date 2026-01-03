import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        printHeader();
        while (true) {
            printMenu();
            int choice = readInt();
            switch (choice) {
                case 1: demoStack(); break;
                case 2: demoQueue(); break;
                case 3: demoLinkedList(); break;
                case 4: demoBST(); break;
                case 5: demoMergeSort(); break;
                case 6: demoQuickSort(); break;
                case 7: demoBFS(); break;
                case 0: System.out.println("Goodbye!"); System.exit(0);
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void printHeader() {
        System.out.println("=== DSA Toolkit (Lite) ===");
    }

    private static void printMenu() {
        System.out.println("\nMenu:");
        System.out.println("1) Stack demo");
        System.out.println("2) Queue demo");
        System.out.println("3) LinkedList demo");
        System.out.println("4) BST demo");
        System.out.println("5) MergeSort demo (prints intermediate states)");
        System.out.println("6) QuickSort demo (prints intermediate states)");
        System.out.println("7) BFS demo (sample graph)");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private static int readInt() {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (Exception e) { return -1; }
    }

    private static void demoStack() {
        Stack s = new Stack();
        s.push(10); s.push(20); s.push(30);
        System.out.println("Pushed 10,20,30 -> " + s);
        System.out.println("Pop -> " + s.pop());
        System.out.println("Now: " + s);
    }

    private static void demoQueue() {
        Queue q = new Queue();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println("Enqueued 1,2,3 -> " + q);
        System.out.println("Dequeue -> " + q.dequeue());
        System.out.println("Now: " + q);
    }

    private static void demoLinkedList() {
        LinkedListDS ll = new LinkedListDS();
        ll.insertAtHead(5); ll.insertAtTail(10); ll.insertAtTail(15);
        System.out.println("List: " + ll);
        System.out.println("Search 10: " + ll.search(10));
        System.out.println("Delete 10: " + ll.deleteFirst(10));
        System.out.println("Now List: " + ll);
    }

    private static void demoBST() {
        BST tree = new BST();
        int[] vals = {50, 30, 20, 40, 70, 60, 80};
        for (int v : vals) tree.insert(v);
        System.out.print("Inorder traversal: ");
        tree.inorderTraversal();
        System.out.println("Search 60: " + tree.search(60));
        System.out.println("Delete 50 (root)"); tree.delete(50);
        System.out.print("Inorder after delete: ");
        tree.inorderTraversal();
    }

    private static void demoMergeSort() {
        System.out.print("Enter integers separated by spaces for MergeSort: ");
        String input = sc.nextLine();
        String[] parts = input.trim().split("\\s+");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        System.out.println("Original: " + Arrays.toString(arr));
        MergeSort.mergeSort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr));
    }


    private static void demoQuickSort() {
        System.out.print("Enter integers separated by spaces for QuickSort: ");
        String input = sc.nextLine();
        String[] parts = input.trim().split("\\s+");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        System.out.println("Original: " + Arrays.toString(arr));
        QuickSort.quickSort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr));
    }


    private static void demoBFS() {
        GraphBFS g = new GraphBFS();
        System.out.print("Enter number of edges in the graph: ");
        int edges = readInt();

        System.out.println("Enter edges (u v) one per line:");
        for (int i = 0; i < edges; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            g.addEdge(u, v);
        }

        System.out.print("Enter starting node for BFS: ");
        int start = readInt();

        List<Integer> order = g.bfs(start);
        System.out.println("BFS traversal order: " + order);
    }
}
