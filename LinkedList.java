public class LinkedList {
    Node head;  
    class Node {
        int value;
        Node next; // constructor to initalise and use 
        Node(int value) {
            this.value = value;
            this.next = null;
        }
    }
    public void printList() {
        Node node = head; 
        while (node != null) { 
            System.out.print(node.value + " -> "); 
            node = node.next; 
        }
        System.out.println("END");
    }
// cant just declare SS,LL we have to declare the type too!
    public static LinkedList merge(LinkedList SS, LinkedList LL) {
        LinkedList mergedList = new LinkedList();
        
        Node a = SS.head;
        Node b = LL.head;
        
        if (a == null) {
            mergedList.head = b;
            return mergedList;
        }
        if (b == null) {
            mergedList.head = a;
            return mergedList;
        }
        
        if (a.value <= b.value) {
            mergedList.head = a;
            a = a.next; 
        } else {
            mergedList.head = b;
            b = b.next; 
        }
        
        Node current = mergedList.head;
        
        while (a != null && b != null) {
            if (a.value <= b.value) {
                current.next = a;
                a = a.next;
            } else {
                current.next = b;
                b = b.next;
            }
            current = current.next; 
        }
        
        if (a != null) {
            current.next = a;
        } else {
            current.next = b;
        }
        
        return mergedList;
    }

    public static void main(String[] args) {
        LinkedList LL = new LinkedList();
        LinkedList SS = new LinkedList();
        
        SS.head = SS.new Node(1);
        Node s2 = SS.new Node(5);
        Node s3 = SS.new Node(15);
        SS.head.next = s2;
        s2.next = s3;
        
        LL.head = LL.new Node(10);
        Node l2 = LL.new Node(20);
        Node l3 = LL.new Node(30);
        LL.head.next = l2;
        l2.next = l3;
        SS.printList();
        LL.printList();
        
        LinkedList mergedList = merge(SS, LL);
        mergedList.printList();
    }
}
// this is a refined version.
//It includes how u can traverse a linkedlist,display it and also merge them together