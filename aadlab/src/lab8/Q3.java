package lab8;


class InsertBottom {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node top = null;

    void push(int data) {

        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    void insertBottom(int data) {

        Node newNode = new Node(data);

        if (top == null) {
            top = newNode;
            return;
        }

        Node temp = top;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    void display() {

        Node temp = top;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        InsertBottom s = new InsertBottom();

        s.push(5);
        s.push(1);
        s.push(2);
        s.push(4);

        System.out.print("Original Stack: ");
        s.display();

        s.insertBottom(7);

        System.out.print("After Insertion: ");
        s.display();
    }
}
