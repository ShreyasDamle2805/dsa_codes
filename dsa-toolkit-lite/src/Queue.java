import java.util.LinkedList;

public class Queue {
    private LinkedList<Integer> data = new LinkedList<>();

    public void enqueue(int x) { data.addLast(x); }
    public int dequeue() {
        if (data.isEmpty()) throw new RuntimeException("Queue is empty");
        return data.removeFirst();
    }
    public int peek() {
        if (data.isEmpty()) throw new RuntimeException("Queue is empty");
        return data.getFirst();
    }
    public boolean isEmpty() { return data.isEmpty(); }
    public int size() { return data.size(); }

    @Override
    public String toString() {
        return data.toString();
    }
}
