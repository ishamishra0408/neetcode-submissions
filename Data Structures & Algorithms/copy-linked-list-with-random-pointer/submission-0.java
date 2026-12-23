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
        HashMap<Node, Node> otc= new HashMap<>();
        otc.put(null, null);

        Node curr= head;

        while(curr!=null){
            if(!otc.containsKey(curr)){
                otc.put(curr, new Node(0));
            }
            otc.get(curr).val = curr.val;

            if(!otc.containsKey(curr.next)){
                otc.put(curr.next, new Node(0));
            }
            otc.get(curr).next = otc.get(curr.next);
            if(!otc.containsKey(curr.random)){
                otc.put(curr.random, new Node(0));
            }
            otc.get(curr).random = otc.get(curr.random);

            curr=curr.next;
        }
        return otc.get(head);
    }
}
