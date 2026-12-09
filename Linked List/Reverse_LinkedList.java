class Solution {
    public ListNode reverseList(ListNode head) {
        
        ListNode prev = null;
        ListNode curr =  head;
        ListNode next;

        while(curr!= null){
         next = curr.next; // Store next node
            curr.next = prev;          // Reverse the link
            prev = curr;               // Move prev forward
            curr = next;  
        
    
}
return prev;
}
}
