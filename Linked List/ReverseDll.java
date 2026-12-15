package LinkedList;

public class Doublyll {
    public   class Node{
        int data ;
        Node next ;
        Node prev ;

        public Node (int data){
            this.data = data ;
            this.next = null ;
            this.prev = null ;
        }

    }
    public  Node head;
    public  Node tail;
    public  int size;

public void reverse(){
        Node curr = head;
        Node prev = null;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            curr.prev = next ;
            prev = curr;
            curr = next;

        }
        head = prev;
    }

 public  void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "<->");
            temp = temp.next ;
        }
        System.out.println("null");
    }

  public static void main(String[]args){
        Doublyll dll = new Doublyll();
        dll.addFirst(1);
        dll.addFirst(2);
        dll.addFirst(3);
        dll.addFirst(4);


dll.reverse();
        dll.print();
  }
}



