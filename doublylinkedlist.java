
public class doublylinkedlist {
    static class Node {
        int value;
        Node next;
        Node prev;
    }
    // Add at end using recursion
    public static Node addatend(int val, Node node) {
        if (node == null) {
            Node head = new Node();
            head.value = val;
            return head;
        }
        if (node.next == null) {
            Node curr = new Node();
            curr.value = val;
            node.next = curr;
            curr.prev = node;
            return node;
        }
        node.next = addatend(val, node.next);
        return node;
    }
    // tail finding
    public static void display(Node head) {
        if (head == null) {
            return;
        }
        System.out.print(head.value + " ");
        display(head.next);
    }
    // Display backward
    public static Node getTail(Node head) {
    if (head == null) {
        return null;
    }

    if (head.next == null) {
        return head;
    }

    return getTail(head.next);
}
// display backward
public static void reverseDisplay(Node tail) {
    if (tail == null) {
        return;
    }

    System.out.print(tail.value + " ");
    reverseDisplay(tail.prev);
}
    // Create doubly linked list
    static Node createDL() {
        Node head = null, prev = null;
        for (int i = 1; i <= 5; i++) {
            Node newNode = new Node();
            newNode.value = i * 10;
            if (head == null) {
                head = newNode;
            }
            if (prev != null) {
                prev.next = newNode;
                newNode.prev = prev;
            }
            prev = newNode;
        }
        return head;
    }
    public static void main(String[] args) {
        Node head = createDL();
        head = addatend(60, head);
        display(head);
        Node tail = getTail(head);
        System.out.println();
        reverseDisplay(tail);   
    }
}
