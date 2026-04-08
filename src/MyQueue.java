public class MyQueue {
    private class Node {
        String billName;
        Node next;
        Node(String billName) {
            this.billName = billName;
        }
    }

    private Node head;
    private Node tail;

    public void add(String bill) {
        Node newNode = new Node(bill);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public String poll() {
        if (isEmpty()) return null;
        String data = head.billName;
        head = head.next;
        if (head == null) tail = null;
        return data;
    }

    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.billName).append(current.next != null ? ", " : "");
            current = current.next;
        }
        return sb.append("]").toString();
    }
}
