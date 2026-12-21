package lab8;


class StackLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    Node top = null;

    void push(int data) {

        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;
    }

    void pop() {

        if (top == null) {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.println("Popped: " + top.data);
        top = top.next;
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

        StackLinkedList s = new StackLinkedList();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);

        s.display();

        s.pop();

        s.display();
    }
}
