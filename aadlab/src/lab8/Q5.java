package lab8;


class Q5 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node top = null;

    // Push element
    void push(int data) {

        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    // Pop element
    int pop() {

        int data = top.data;
        top = top.next;

        return data;
    }

    // Insert element in sorted order
    void sortedInsert(int data) {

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

    // Sort the stack
    void sort() {

        Node sortedTop = top;
        top = null;

        while (sortedTop != null) {

            int value = sortedTop.data;
            sortedTop = sortedTop.next;

            sortedInsert(value);
        }
    }

    
    void displayReverse(Node temp) {

        if (temp == null) {
            return;
        }

        displayReverse(temp.next);

        System.out.print(temp.data + " ");
    }

    void display() {
        displayReverse(top);
        System.out.println();
    }

    public static void main(String[] args) {

        Q5 s = new Q5();

        s.push(3);
        s.push(1);
        s.push(4);
        s.push(2);

        System.out.print("Original Stack: ");
        s.display();

        s.sort();

        System.out.print("Sorted Stack (Bottom to Top): ");
        s.display();
    }
}
