public class MyLinkedList {
    private Node head;

    public class Node {
        BankAccount data;
        Node next;
        Node(BankAccount data) {
            this.data = data;
        }
    }

    public void add(BankAccount account) {
        Node newNode = new Node(account);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public Node getHead() {
        return head;
    }

    public boolean isEmpty() {
        return head == null;
    }
    public void displayAll() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data); // Использует toString() из BankAccount
            current = current.next;
        }
    }
}
