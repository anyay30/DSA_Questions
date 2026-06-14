class Node{
    int data;
    Node next;
    Node back;
    Node(int data1,Node next1,Node back1){
        this.data = data1;
        this.next = next1;
        this.back = back1;
    }
    
    Node(int data1){
        this.data=data1;
        this.next=null;
        this.back=null;
    }
};
public class Doublell {
    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }  
    public static Node convertArray2LL(int[] a){
        Node head=new Node(a[0]);
        Node pre=head;
        for(int i=1;i<a.length;i++){
            Node temp=new Node(a[i],null,pre);
            pre.next=temp;
            temp.back=pre;
            pre=temp;
        }
        return head;
    }

    public static Node insertatHead(Node head,int d){
        Node temp=new Node(d);
        temp.next=head;
        if (head != null) {
            head.back=temp;
        }
        head = temp;
        return head;
    }

    public static Node insertatTail(Node tail,int d){
        Node temp=new Node(d);
        if (tail != null) {
            tail.next=temp;
            temp.back=tail;
        }
        return temp;
    }

    public static Node insertatK(Node tail ,Node head,int pos,int d)
{
//start
if(pos==1){
        head = insertatHead(head,d);
        return head;
}
Node temp=head;
int c=1;
while(c<pos-1){
    temp=temp.next;
    c++;
}
//end
if(temp.next==null){insertatTail(tail,d);
    return head;
}
//create node for d
Node nodetoinsert=new Node(d);
nodetoinsert.next=temp.next;
temp.next.back=nodetoinsert;
temp.next=nodetoinsert;
nodetoinsert.back=temp;
    return head;
}

public static void main(String[] args) {
        int a[]={2,3,5,6};
        Node head=convertArray2LL(a);
        
        head = insertatHead(head, 1);
        // find current tail
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail = insertatTail(tail, 9);
        Node temp=head;

        insertatK(tail, head, 3, 11);
        insertatK(tail, head, 6,34);

        //head=insertatK(head,10,5);
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
