/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        if (head == null) return null;
        Node newHead = new Node(head.val);
        Node oldTmp=head.next;
        Node newTmp=newHead;

        //unorder map
        Map<Node,Node> map=new HashMap<>();
        map.put(head,newHead);
        //1. create a copy exactly of the nodes of linked list
        while(oldTmp!=null)
        {
            Node copyNode= new Node(oldTmp.val);

            //create a map for random pointers
            map.put(oldTmp,copyNode);

            newTmp.next=copyNode;
            newTmp=newTmp.next;
            oldTmp=oldTmp.next;
        }

        //2. Now copy the random pointers of the list
        oldTmp=head;
        newTmp=newHead;

        while(oldTmp!=null)
        {
            newTmp.random = map.getOrDefault(oldTmp.random,null);
            newTmp=newTmp.next;
            oldTmp=oldTmp.next;
        }

        return newHead;
    }
}
