import java.util.*;

public class HashingDemo {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- Hashing Module ---");
        System.out.println("Example problem: Count frequency of integers in an array");

        System.out.print("Enter integers separated by spaces: ");
        String[] parts = sc.nextLine().trim().split("\\s+");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) arr[i] = Integer.parseInt(parts[i]);

        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) freq.put(num, freq.getOrDefault(num, 0) + 1);

        System.out.println("Frequencies:");
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
