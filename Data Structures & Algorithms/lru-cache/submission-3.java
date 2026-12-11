public class ListNode {
    int val;
    int key;
    ListNode next;
    ListNode prev;
    ListNode() {}
    ListNode(int val, int key) {
        this.val = val;
        this.key = key;
    }

    ListNode(int val, int key, ListNode next, ListNode prev) {
        this.val = val;
        this.next = next;
        this.prev = prev;
        this.key = key;
    }
}

class LRUCache {
    ListNode head = new ListNode(-1, -1);
    ListNode tail = new ListNode(-1, -1);

    ListNode temp = head;
    HashMap<Integer, ListNode> map = new HashMap<>();
    int cap;

    public LRUCache(int capacity) {
        cap = capacity;

        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        
        if (map.containsKey(key)) {
            update(key);
            ListNode node = map.get(key);
            return node.val;
        }

        return -1;
    }

    public void put(int key, int value) {
        
        if(map.containsKey(key)){
            update(key, value);
        }else{
        
        if (map.size() >= cap) {
            removeNode();
        }

        ListNode node = new ListNode(value, key);
        ListNode temp = head.next;
        head.next = node;
        node.prev = head;

        node.next = temp;
        temp.prev = node;
        
        map.put(key, node);
        }
        //display();
    }

    public void update(int key, int value) {
        ListNode node = map.get(key);
        ListNode prevNode = node.prev;
        ListNode nextNode = node.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;

        node.val = value;

        ListNode temp = head.next;
        head.next = node;
        node.prev = head;

        node.next = temp;
        temp.prev = node;

    }
    

    public void update(int key) {
        ListNode node = map.get(key);
        ListNode prevNode = node.prev;
        ListNode nextNode = node.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;

        ListNode temp = head.next;
        head.next = node;
        node.prev = head;

        node.next = temp;
        temp.prev = node;

       // display();
    }
    public void removeNode() {
       
        ListNode lastNode = tail.prev;
        ListNode secondLast = lastNode.prev;
        map.remove(lastNode.key);

        secondLast.next = tail;
        tail.prev = secondLast;

    }

    public void display(){
        ListNode temp = head;

        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }

        System.out.println(map.size());
    }
}
