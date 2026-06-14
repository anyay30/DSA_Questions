class Node{
    int data;
    Node next;
    Node(int data1,Node next1){
        this.data = data1;
        this.next = next1;
    }
    
    Node(int data1){
        this.data=data1;
        this.next=null;
    }
};
public class test2 {
    
    private static Node convertArray2LL(int[] a){
    Node head=new Node(a[0]);
    Node mover=head;
    for(int i=1;i<a.length;i++){
        Node temp=new Node(a[i]);
        mover.next=temp;
        mover=temp;
    }
    return head;
    }

    static Node insertatK(Node head, int ele, int k) {
    if(head == null){
        return (k == 1) ? new Node(ele) : null;
    }

    if(k == 1){
        return new Node(ele, head);
    }

    int c = 1;
    Node temp = head;

    while(temp.next != null && c < k - 1){
        temp = temp.next;
        c++;
    }

    if(c == k - 1){
        Node x = new Node(ele, temp.next);
        temp.next = x;
    }

    return head;
}

    public static void main(String[] args) {
    int a[]={2,3,5,6};
    Node head=convertArray2LL(a);
    
    Node temp=head;
    head=insertatK(head,10,5);
    while (temp != null) {
    System.out.print(temp.data + " ");
    temp = temp.next;
}
    }
}
