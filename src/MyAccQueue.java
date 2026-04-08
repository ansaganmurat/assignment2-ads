public class MyAccQueue {
    private class Node {
        BankAccount data;
        Node next;
        Node(BankAccount data) {
            this.data = data;
        }
    }

    private Node head, tail;

    public void add(BankAccount account) {
        Node newNode = new Node(account);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public BankAccount poll() {
        if (head == null) return null;
        BankAccount account = head.data;
        head = head.next;
        if (head == null) tail = null;
        return account;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void displayPending() {
        Node current = head;
        while (current != null) {
            System.out.println("- " + current.data.username);
            current = current.next;
        }
    }
}
