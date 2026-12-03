package linkedlist;



public class SingleLinkedList {
	
	Node head = null;
	
	public void add(int data) {
		Node node = new Node(data);
		if(head==null) {
			head = node;
			return;
		}else {
			Node curr = head;
			while(curr.next!=null) {
				curr = curr.next;
			}
			curr.next = node;
		}
	}
	public void printNodes() {
		Node cur = head;
		while(cur!=null) {
			System.out.print(cur.data+"->");
			cur = cur.next;
		}
		System.out.print("null");
	}
	
}
