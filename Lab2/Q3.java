package Lab2;
import java.util.Scanner;
class Node {
    int val;
    Node prev;
    Node next;
}
public class Q3 {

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
    static Node addAfterPosition(Node head, int val, int p) {
        Node newNode = new Node();
        newNode.val = val;
        Node temp = head;
        for (int i = 0; i < p; i++) {
            temp = temp.next;
        }
        Node next = temp.next;
        newNode.prev = temp;
        newNode.next = next;
        temp.next = newNode;
        if (next != null) {
            next.prev = newNode;
        }
        return head;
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
        int p = sc.nextInt();
        head = addAfterPosition(head, x, p);
        printForward(head);
        printBackward(head);
    }
}

