package Lab2;
import java.util.Scanner;
class Node {
    int val;
    Node prev;
    Node next;
}

public class Q4 {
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
    static boolean isPalindrome(Node head) {

        if (head == null) {
            return true;
        }
        Node left = head;
        Node right = head;
        while (right.next != null) {
            right = right.next;
        }
        while (left != right && left.prev != right) {
            if (left.val != right.val) {
                return false;
            }
            left = left.next;
            right = right.prev;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node head = null;
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            head = addAtEnd(head, val);
        }
        if (isPalindrome(head)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
