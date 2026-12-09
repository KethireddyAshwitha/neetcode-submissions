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
       Node temp = head;
       Node tempHead = new Node(-1);
       Node deepHead = tempHead;
       HashMap<Node, Node> map = new HashMap<>();

       while(temp != null){
            Node node = new Node(temp.val);
            map.put(temp, node);
            tempHead.next = node;
            tempHead = tempHead.next;
            temp = temp.next;
       }

       temp = head;
       Node tempNode = deepHead.next;

       while(temp != null){
            Node rand = temp.random;
            Node deepRandom = map.get(rand);
            tempNode.random = deepRandom;

            temp = temp.next;
            tempNode = tempNode.next;
       }

       return deepHead.next;
    }
}
