package datatypes;

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedList {
    Node head;
    public void addFirst(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    public void printList() {
        Node currNode = head;

        if (currNode == null) {
            System.out.println("LL Is Empty");
            return;
        }
        while (currNode.next != null) {
            System.out.println(currNode.data + "->");
            currNode = currNode.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.addFirst("IS");
        list.addFirst("A");
        list.addFirst("LIST");
        list.printList();
    }
}
