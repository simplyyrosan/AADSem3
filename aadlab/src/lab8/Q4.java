package lab8;


class SortedStack {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node top = null;

    void pushSorted(int data) {

        Node newNode = new Node(data);

        if (top == null || data >= top.data) {
            newNode.next = top;
            top = newNode;
            return;
        }

        Node temp = top;

        while (temp.next != null &&
               temp.next.data > data) {

            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    void display() {

        Node temp = top;

        System.out.print("Stack: ");

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        SortedStack s = new SortedStack();

        s.pushSorted(4);
        s.pushSorted(2);
        s.pushSorted(1);
        s.pushSorted(3);

        s.display();
    }
}
