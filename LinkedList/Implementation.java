import java.util.*;

public class Implementation {
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }

    }
     public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node a=new Node(5);
        //System.out.println(a.next);
        Node b=new Node(9);
        Node c=new Node(4);
        a.next=b;
        b.next=c;

  //for displaying
        display(a);
        // System.out.println(a.data);
        // System.out.println(a.next.data);
        // System.out.println(a.next.next.data);

        // Node temp=a;
        // for(int i=0;i<3;i++){
        //     System.out.println(temp.data);
        //     temp=temp.next;
        // }

        // Node temp=a;
        // while(temp!=null){
        //     System.out.println(temp.data+" ");
        //     temp=temp.next;
        // }


    }
}
