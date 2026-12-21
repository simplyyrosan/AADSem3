package lab8;

class ReverseStack {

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

    
    void reverse() {

        Node prev = null;
        Node current = top;
        Node next;

        while (current != null) {

            next = current.next;
            current.next = prev;

            prev = current;
            current = next;
        }

        top = prev;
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

        ReverseStack s = new ReverseStack();

    
        s.push(4);
        s.push(3);
        s.push(2);
        s.push(1);

        System.out.print("Original Stack: ");
        s.display();

        s.reverse();

        System.out.print("Reversed Stack: ");
        s.display();
    }
}
