class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class DoublyLinkedList {
    Node head;

    void append(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null)
            temp = temp.next;
        temp.next = newNode;
        newNode.prev = temp;
    }

    void deleteAll(int value) {
        Node current = head;
        while (current != null) {
            if (current.data == value) {
                if (current.prev != null)
                    current.prev.next = current.next;
                else
                    head = current.next;
                if (current.next != null)
                    current.next.prev = current.prev;
            }
            current = current.next;
        }
    }

    void display() {
        Node temp = head;
        if (temp == null) {
            System.out.println("List is empty.");
            return;
        }
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print(" ⇄ ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class DeleteAllOccurrences {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.append(10);
        list.append(20);
        list.append(30);
        list.append(20);
        list.append(40);

        System.out.print("Initial List: ");
        list.display();

        int valueToDelete = 20;
        System.out.println("Deleting all occurrences of: " + valueToDelete);

        list.deleteAll(valueToDelete);

        System.out.print("Updated List: ");
        list.display();
    }
}
