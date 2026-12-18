import java.util.Scanner;
class Node {
    int val;
    Node prev;
    Node next;
}
public class Q2 {=
    static Node addAtEnd(Node head, int val) {
        Node newNode = new Node();
        newNode.val = val;
        if (head == null) {
            return newNode;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
        return head;
    }
    static Node addAtBeginning(Node head, int val) {
        Node newNode = new Node();
        newNode.val = val;
        newNode.next = head;
        if (head != null) {
            head.prev = newNode;
        }
        return newNode;
    }
    static void printForward(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    static void printBackward(Node head) {
        if (head == null) {
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node head = null;
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            head = addAtEnd(head, val);
        }
        int x = sc.nextInt();
        int y = sc.nextInt();
        head = addAtBeginning(head, x);
        head = addAtEnd(head, y);
        printForward(head);
        printBackward(head);
    }
}

