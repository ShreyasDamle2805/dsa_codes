public class LinkedListDS {
    private static class Node {
        int val;
        Node next;
        Node(int v) { val = v; }
    }

    private Node head;

    public void insertAtHead(int x) {
        Node n = new Node(x);
        n.next = head;
        head = n;
    }

    public void insertAtTail(int x) {
        Node n = new Node(x);
        if (head == null) { head = n; return; }
        Node cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = n;
    }

    public boolean deleteFirst(int x) {
        if (head == null) return false;
        if (head.val == x) { head = head.next; return true; }
        Node cur = head;
        while (cur.next != null && cur.next.val != x) cur = cur.next;
        if (cur.next == null) return false;
        cur.next = cur.next.next;
        return true;
    }

    public boolean search(int x) {
        Node cur = head;
        while (cur != null) {
            if (cur.val == x) return true;
            cur = cur.next;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            sb.append(cur.val);
            if (cur.next != null) sb.append(" -> ");
            cur = cur.next;
        }
        return sb.toString();
    }
}
