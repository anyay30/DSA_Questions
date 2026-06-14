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
public class test {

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
    private static int lengthOfLL(Node head){
        int c=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            c++;
        }
        return c;
    }

    public static Node removesHead(Node head){
        if(head==null) return head;
        head=head.next;
        return head;
    }

    public static Node removeTail(Node head){
        if(head==null|| head.next==null)return null;
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        return head;
    }

// public static Node removeK(Node head,int k){
// if(head==null) return head;
// if(k==1) return head.next;
// int c=0;
// Node temp=head;
// Node pre=null;
// while(temp!=null){
//     c++;
//     if(c==k){
//     pre.next=pre.next.next;
//     break;}
//     pre=temp;
// temp=temp.next;
// }
// return head;
// }

public static Node deleteByValue(Node head, int value) {
    if (head == null) return null;

    if (head.data == value) return head.next;

    Node prev = head;
    Node curr = head.next;

    while (curr != null && curr.data != value) {
        prev = curr;
        curr = curr.next;
    }

    if (curr != null) {
        prev.next = curr.next;
    }

    return head;
}

static Node insertHead(Node head,int val){
    return new Node(val,head);
}
 
static Node insertTail(Node head,int val){
    if(head==null){
        return new Node(val);
    }
    Node temp=head;
    while(temp.next!=null){
        temp=temp.next;
    }
    Node newNode=new Node(val);
    temp.next=newNode;
    return head;
}
public static void main(String[] args) {
    int a[]={2,3,5,6};
    //Node y=new Node(a[3]);
    //System.out.println(y.data);
    Node head=convertArray2LL(a);
    // Node temp=head;
    // System.out.println(lengthOfLL(head));

    // while(temp!=null){
    //  //   System.out.println(temp.data+" ");
    //     temp=temp.next;

    // head=removesHead(head);
    // System.out.println(head.data);

    // head=removeTail(head);
    // System.out.println(head.data);

    //head=new Node(12,head);

   // head=deleteByValue(head,5);

   head=insertTail(head,24);
    Node temp = head;
while (temp != null) {
    System.out.print(temp.data + " ");
    temp = temp.next;
}
    }
}



