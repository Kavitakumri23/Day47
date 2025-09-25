package Com.Kavita.SingleLinkedList;

public class InsertAtFirst {
        private Node head;
        private Node tail;
        private int size;

        public InsertAtFirst() {
            this.size = 0;
        }

        // Insert at beginning
        public void insertFirst(int val) {
            Node node = new Node(val);
            node.next = head;
            head = node;

            if (tail == null) {
                tail = head;
            }
            size++;
        }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }


    // Node class (inner class)
    private class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }


    public static void main(String[] args) {
        InsertAtFirst list = new InsertAtFirst();

        list.insertFirst(10);
        list.insertFirst(20);


        list.display();
        // Output: 20 -> 10 -> 25 -> 30 -> END
    }
}
