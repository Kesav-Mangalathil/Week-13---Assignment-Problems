class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;

    void createLoop() {
        if (head == null || head.next == null)
            return;
        Node temp = head;
        Node loopNode = null;
        int count = 1;
        while (temp.next != null) {
            if (count == 3)
                loopNode = temp;
            temp = temp.next;
            count++;
        }
        temp.next = loopNode;
    }

    boolean detectAndRemoveLoop() {
        Node slow = head, fast = head;
        while (slow != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                removeLoop(slow);
                return true;
            }
        }
        return false;
    }

    void removeLoop(Node loopNode) {
        Node ptr1 = head;
        Node ptr2 = loopNode;

        while (ptr1 != ptr2) {
            ptr1 = ptr1.next;
            ptr2 = ptr2.next;
        }

        Node temp = ptr1;
        while (temp.next != ptr1)
            temp = temp.next;
        temp.next = null;
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print(" → ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class DetectAndRemoveLoop {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.head = new Node(10);
        list.head.next = new Node(20);
        list.head.next.next = new Node(30);
        list.head.next.next.next = new Node(40);
        list.head.next.next.next.next = new Node(50);

        System.out.println("Initial List: 10 → 20 → 30 → 40 → 50");
        System.out.println("Creating a loop where 50 points back to 30...");

        list.createLoop();

        if (list.detectAndRemoveLoop()) {
            System.out.println("Loop detected and removed → ");
            list.display();
        } else {
            System.out.println("No loop detected.");
        }
    }
}
