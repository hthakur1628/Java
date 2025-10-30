// // import java.util.*;
// public class linklist {

     
    
//     private Node head;
//     private Node tail;
//     private int size ;

//     public linklist(){
//         this.size= 0;
//     }
//     public void insertfirst(int val){
//         Node node = new Node(val);
//         node.next = head;
//         head = node ;

//         if(tail == null ){
//             tail = head ;
//         }
//         size += 1;
//     }
//     public void display(){
//         Node temp = head;
//         while(temp != null){
//             System.out.println(temp.value + " ->" );
//             temp = temp.next;
//         }
//     }

//    private class Node{
//     private int value ;
//     private Node next ;
//     private Node(int value){
//         this.value = value;
//     }
//     public Node(int value , Node next ){
//         this.value = value;
//         this.next = next ;
//     }
//    }
//    public static void main(String[] args){
//         linklist list = new linklist();
//         list.insertfirst(1);
//         list.insertfirst(2);
//         list.insertfirst(8);
//         list.insertfirst(17);

//         list.display();
//      }
// }


// this is to add the elemnt in the link list 
public class linklist {
    public static class Node{
        int data ; 
        Node next ;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head ; 
    public static Node tail ;

   public void addFirst(int data){
    // create the new node 
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return ; 
        }
        // then newNode next = head 
        newNode.next = head; //link   
        // head change krne se jo address ha mtlb next vo change nhi ho skta 
        // head = NewNode
        head = newNode;    
    }
       
    public static void main(String args[]){
        linklist ll = new linklist(); 
        ll.addFirst(1);
        ll.addFirst(2);
    }
}