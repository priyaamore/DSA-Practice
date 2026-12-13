 // Remove loop in  lInkedList
    public static void removeLoop(){
        Node slow = head;
        Node fast = head;
        boolean cycle  = false;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                cycle = true;
                break;
            }
        }

        if(!cycle){
            return;
        }

        slow = head;
  Node prev = null;
       
           
            //  find matching Node 
           
            while(slow != fast){
                prev = fast;
                slow = slow.next;
                fast = fast.next;
            }
            prev.next = null;

        }   

    public static void main(String[]args){
       head = new Node(1);
       Node temp = new Node(2);
       head.next = temp;
       head.next.next = new Node(1);
       head.next.next.next = temp;

       LinkedList2 ll = new LinkedList2();
       
       removeLoop();
       ll.print();

    }

}
