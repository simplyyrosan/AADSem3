package lab7;


class ReverseDisplay {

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

        if (head == null) {
            head = newNode;
            return;
        }

        if (data <= head.data) {
            newNode.next = head;
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }
    }

    // Recursive reverse printing
    void printReverse(Node temp) {

        if (temp == null) {
            return;
        }

        printReverse(temp.next);

        System.out.print(temp.data + " ");
    }

    public static void main(String[] args) {

        ReverseDisplay list = new ReverseDisplay();

        int[] arr = {10, 5, 20, 3, 15, 8};

        for (int x : arr) {
            list.insert(x);
        }

        System.out.println("Reverse Linked List:");

        list.printReverse(list.head);
    }
}
