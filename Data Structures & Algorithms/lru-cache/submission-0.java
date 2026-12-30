public class Node
{
    int key;
    int val;
    Node prev;
    Node next;

    public Node(int key,int val)
    {
        this.key=key;
        this.val=val;
        this.prev=null;
        this.next=null;
    } 
}

class LRUCache {

    private int capacity;
    private HashMap<Integer,Node> map;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        this.map=new HashMap<>();
        this.head=new Node(0,0);
        this.tail=new Node(0,0);
        this.head.next=this.tail;
        this.tail.prev=this.head;
    }

    private void remove(Node node)
    {
         Node prev=node.prev;
         Node next=node.next;

         prev.next=next;
         next.prev=prev;
    }

    private void insert(Node node)
    {
        //beacuse we are keeping tail as dummy node 
        Node prev=this.tail.prev;
        prev.next=node;
        node.prev=prev;
        node.next=this.tail;
        this.tail.prev=node;
    }
    
    public int get(int key) {

        if(map.containsKey(key))
        {
           Node node=map.get(key);
           remove(node);
           insert(node);
           return node.val;
        }

        return -1;
        
    }
    
    public void put(int key, int value) {

        //if value is already their just update the value
        if(map.containsKey(key)) 
        {
            remove(map.get(key));
        }
        Node newNode = new Node(key,value);
        map.put(key,newNode);
        insert(newNode);

        if(map.size()>this.capacity)
        {
            Node lru = this.head.next;
            remove(lru);
            map.remove(lru.key);
        }
        
    }
}
