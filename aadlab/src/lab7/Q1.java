package lab7;

class Q1 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    Node head = null;

    void insert(int data) {

        Node newNode = new Node(data);

        // First node
        if (head == null) {
            head = newNode;
            return;
        }

        // Insert at beginning
        if (data <= head.data) {
            newNode.next = head;
            head = newNode;
        }

        // Insert at end
        else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }
    }

    void display() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        Q1 list = new Q1();

        int[] arr = {10, 5, 20, 3, 15, 8};

        for (int x : arr) {
            list.insert(x);
        }

        System.out.println("Linked List:");
        list.display();
    }
}
