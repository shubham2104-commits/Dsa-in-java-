import java.util.*;

//  how to create a NODE 
//  Node node = new Node();
    // Node node2 = new Node();
    // Node node3 = new Node();
//  node.value = 1;
// node2.value = 2;
// node3.value = 3;

//  connecting the nodes
//  node.next=node2;
// node2.next=node3;
//  node3.next=null;

// public class Main {
//     static class Node {
//         int value;
//         Node next;
//  constructor to initialize the node with a value
//         Node(int value) {
//             this.value = value;
//         }
//     }
//     static Node buildList(int value, int n) {
//         if (value > n) {
//             return null;
//         }

//         Node node = new Node(value);
//         node.next = buildList(value+1, n);
//         return node;
//     }

//     static void printList(Node node) {
//         if (node == null) {
//             return;
//         }

//         System.out.print(node.value);
//         if (node.next != null) {
//             System.out.print(" -> ");
//         }
//         printList(node.next);
//     }

//     public static void main(String[] args) {
//         int n = 100;
//         Node head = buildList(1, n);
//         printList(head);
//         System.out.println();
//     }
// }



public class singlelinkedlist {
    static class Node {
        int value;
        Node next;
    }
    public static Node addatend(int val, Node node) {
        // Base case: empty list
        if (node == null) {
            Node head = new Node();
            head.value = val;
            return head;
        }
        // Base case: last node
        if (node.next == null) {
            Node curr = new Node();
            curr.value = val;
            node.next = curr;
            return node;
        }
        // Recursive call
        node.next = addatend(val, node.next);
        return node;
    }
    // print the linked list
    public static void display(Node head) {
        if (head == null) {
            return;
        }
        System.out.print(head.value + " ");
        display(head.next);
    }
    //  main method and loop to create linkedlist
    public static void main(String[] args) {
        Node head = null;
        for (int i = 1; i <= 7; i++) {
            head = addatend(i, head);
        }
        System.out.println("Linked List:"); 
        display(head);

        // System.out.println( "\nTarget element found in the linked list: " + search(head, 3, 1));
        System.out.println(cycleLength(head));
    }
    //  sum of elements in the linked list
// int sum = 0;
//     public static int sum(Node head) {
//         if (head == null) {
//             return 0;
//         }

//         return head.value + sum(head.next);
//     }
//  find mamimum element in linked list
    // public static int max (Node head){
    //     if (head == null){
    //         return 0;
    //     }
    //     int max = max(head.next);
    //     int result = Math.max(max,head.value);
    //     return result;
    // }
    //  find the target element in the linked list
//     public static int search(Node head, int target,int index) {
//         if (head == null) {
//             return -1 ;
//         }
        
//         if (head.value == target) {
//             return index;
//         }

//         return search(head.next, target, index + 1);
//     }
//  count the no of elements divisible by 3

// public static int divisible (Node head){
//     if(head == null){
//         return 0;
//     }
//     int count = 0;
//     if (head.value % 3 == 0){
//          count += 1;
// }
//     return count + divisible(head.next);
// }

//  count the no of nodes in linked list 
// public static int countnodes(Node head ){
//     if (head == null){
//         return 0;
//     }
//     int count = 0;
//     while ( head != null ){
//         count++;
//         head = head.next;
//     }
//     return count;
// }
// middle of linkedlist 
//  public static Node findmiddleNode (Node head){
//     int count = countnodes(head);

//     //  now find the count/2 node
//     int cnt = 0;
//     while ( cnt< count / 2){
//         cnt++;
//         head = head.next;
//     }
//     return head; 
// }
// public static boolean detectcycle(Node head){
  
//     while(head!=null){
//       if ( head.value == -1) {
//      return true;
// }
//     head.value = -1;  // marks visited
//     head = head.next;

// }
// return false;

// using two pointers

// Node slow = head, fast = head;
// while(fast!=null && fast.next!=null){
//     slow = slow.next;
//     fast = fast.next.next;
//     if (slow == fast) return true;
// }
// return false;
//  }


// Iterate through the linked list to find the cycle length
public static int cycleLength(Node head) {

    Node slow = head;
    Node fast = head;

    // Detect cycle
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;

        if (slow == fast) {

            // Cycle detected: count its length
            Node temp = slow.next;
            int count = 1;

            while (temp != slow) {
                count++;
                temp = temp.next;
            }

            return count;
        }
    }

    return 0; // No cycle
}
}