package Com.Kavita.SingleLinkedList;

 public class LL {
     private Node head;
     private Node tail;
     private int size;

     public LL() {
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

     // Insert at end
     public void insertLast(int val) {
         if (tail == null) {
             insertFirst(val);
             return;
         }
         Node node = new Node(val);
         tail.next = node;
         tail = node;
         size++;
     }

     // Insert at specific index
     public void insertAtIndex(int val, int index) {
         if (index == 0) {
             insertFirst(val);
             return;
         }
         if (index == size) {
             insertLast(val);
             return;
         }

         Node temp = head;
         for (int i = 1; i < index; i++) {
             temp = temp.next;
         }

         Node node = new Node(val, temp.next);
         temp.next = node;
         size++;
     }

     // Display the list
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

 }
