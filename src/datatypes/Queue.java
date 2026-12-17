package datatypes;

public class Queue {

    Node front;
    Node rear;

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            next = null;
        }
    }

    void enqueue(String value) {

        Node newNode = new Node(value);

        if (front == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    void dequeue() {

        if (front == null) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Removed: " + front.data);

        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    void peek() {

        if (front == null) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Front: " + front.data);
        }
    }

    void display() {

        Node temp = front;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
