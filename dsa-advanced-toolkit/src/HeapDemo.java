import java.util.*;

public class HeapDemo {
    private static Scanner sc = new Scanner(System.in);

    public static void run() {
        while (true) {
            System.out.println("\n--- Heap / PriorityQueue Module ---");
            System.out.println("1) MinHeap demo");
            System.out.println("2) MaxHeap demo");
            System.out.println("3) Find Kth largest element");
            System.out.println("4) Find Kth smallest element");
            System.out.println("0) Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1: minHeapDemo(); break;
                case 2: maxHeapDemo(); break;
                case 3: kthLargest(); break;
                case 4: kthSmallest(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ------------------- MinHeap -------------------
    private static void minHeapDemo() {
        System.out.print("Enter integers separated by space: ");
        int[] arr = Arrays.stream(sc.nextLine().trim().split("\\s+")).mapToInt(Integer::parseInt).toArray();
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : arr) minHeap.add(num);

        System.out.println("MinHeap elements removed in order:");
        while (!minHeap.isEmpty()) System.out.print(minHeap.poll() + " ");
        System.out.println();
    }

    // ------------------- MaxHeap -------------------
    private static void maxHeapDemo() {
        System.out.print("Enter integers separated by space: ");
        int[] arr = Arrays.stream(sc.nextLine().trim().split("\\s+")).mapToInt(Integer::parseInt).toArray();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) maxHeap.add(num);

        System.out.println("MaxHeap elements removed in order:");
        while (!maxHeap.isEmpty()) System.out.print(maxHeap.poll() + " ");
        System.out.println();
    }

    // ------------------- Kth Largest -------------------
    private static void kthLargest() {
        System.out.print("Enter integers separated by space: ");
        int[] arr = Arrays.stream(sc.nextLine().trim().split("\\s+")).mapToInt(Integer::parseInt).toArray();
        System.out.print("Enter K: ");
        int k = Integer.parseInt(sc.nextLine().trim());

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : arr) {
            minHeap.add(num);
            if (minHeap.size() > k) minHeap.poll();
        }
        System.out.println("Kth largest element: " + minHeap.peek());
    }

    // ------------------- Kth Smallest -------------------
    private static void kthSmallest() {
        System.out.print("Enter integers separated by space: ");
        int[] arr = Arrays.stream(sc.nextLine().trim().split("\\s+")).mapToInt(Integer::parseInt).toArray();
        System.out.print("Enter K: ");
        int k = Integer.parseInt(sc.nextLine().trim());

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) {
            maxHeap.add(num);
            if (maxHeap.size() > k) maxHeap.poll();
        }
        System.out.println("Kth smallest element: " + maxHeap.peek());
    }
}
