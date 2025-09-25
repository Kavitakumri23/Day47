//import Com.Kavita.SingleLinkedList.LL;
import Com.Kavita.SingleLinkedList.Remove;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main (String[]args){
            Remove list = new   Remove();


                list.insertFirst(10);
            list.insertFirst(20);
            list.insertFirst(30);
            list.insertFirst(40);
            list.insertFirst(50);

                    list.insertLast(30);
                    list.insertAtIndex(25, 2);

                    list.display();
                    // Output: 20 -> 10 -> 25 -> 30 -> END

            System.out.println("Removed: " + list.removeFirst()); // removes 20
            list.display();  // 10 -> 25 -> 30 -> END

            System.out.println("Removed: " + list.removeLast()); // removes 30
            list.display();  // 10 -> 25 -> END

            System.out.println("Removed: " + list.removeAtIndex(1)); // removes 25
            list.display();  // 10 -> END
                }
            }


