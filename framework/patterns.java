// class patternss{
// public static void main(String args[]){
//     int i,j,n=5;
//     for(i=0;i<n;i++){
// //spaces
// for(j=0;j<=n-i-1;j++){
//     System.out.print(" ");
// }
// //star
// for(j=0;j<2*i+1;j++){
//     System.out.print("*");
// }
//spaces
// for(j=0;j<n-1-i;j++){
//     System.out.print(" ");
// }
// System.out.println();
//     }
// }
// }
// class patternss{
//     public static void main(String args[]){
//         int n=5,i,j;
//         for(i=5;i>0;i--){
//             for(j=0;j<n-i+1;j++){
//                 System.out.print(" ");
//             }
//             for(j=0;j<2*i-1;j++){
//                 System.out.print("*");
//             }
//             for(j=0;j<n-i+1;j++){
//                 System.out.print(" ");
//             }
//             System.out.println();
//         }
 //     }
 // }
// class patternss{
//     public static void main(String args[]){
//         int revN=0,ld,n=6556;
//         int temp=n;
//         while(n>0){
//             ld=n%10;
//             n=n/10;
//             revN=(revN*10)+ld;
//         }
//         if(revN==temp){
//             System.out.println("palindrome");
//         }
//         else{
//             System.out.println("not palindrome");
//         }
//     }
// }
// class patternss{
//     public static void main(String args[]){
//         int n=1634,temp=n,sum=0,ld;
//         while(n>0){
//             ld=n%10;
//             sum=sum+(ld*ld*ld*ld);
//             n=n/10;
//         }
//         if(sum==temp)
//         System.out.println("armstrong");
//         else
//         System.out.println("not");
//     }
// }
//  class patternss{/      //all dividion
      //public static void main(String[] args) {
       // int n=36;
//          for(int i=1;i<n;i++){
///         if(n%i==0){
//   System.out.println(i);
 //     }
// //     }

//     }
// }
// class patternss{
//     public static void main(String[] args) {
//         int i,n=8,count=0;
//         for(i=1;i<=n;i++){
//             if(n%i==0){
//              count++;
//             }
//         }
//             if(count==2){
//                 System.out.println("prime");
//             }
//             else
//             System.out.println("not prime");
//         }
//     }
//for finding gcd using eucledian method
// class patternss{
//   public static void main(String[] args) {
//     int a=52,b=10;
//     while(a>0&&b>0){
// if(a>b)
//  a=a%b;
// else
// b=b%a;
//     }
//     if(a==0)
//     System.out.print(b);
//     else
//     System.out.println(a);
//   }
// }
import java.util.Scanner;

class Queue {
    private int[] arr;
    private int front, rear;
    private int capacity;

    // Constructor to initialize the queue
    public Queue(int size) {
        capacity = size;
        arr = new int[capacity];
        front = -1;
        rear = -1;
    }

    // Check if the queue is full
    public boolean isFull() {
        return rear == capacity - 1;
    }

    // Check if the queue is empty
    public boolean isEmpty() {
        return front == -1;
    }

    // Enqueue (add an element to the queue)
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot enqueue " + value);
        } else {
            if (front == -1) {
                front = 0;  // If the queue is empty, set front to 0
            }
            rear++;
            arr[rear] = value;
            System.out.println(value + " enqueued to the queue");
        }
    }

    // Dequeue (remove an element from the queue)
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot dequeue");
            return -1;
        } else {
            int dequeuedValue = arr[front];
            if (front == rear) {  // If there is only one element
                front = rear = -1;
            } else {
                front++;
            }
            return dequeuedValue;
        }
    }

    // Display the elements in the queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    // Main function to test the Queue operations
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue q = new Queue(5);  // Queue size is 5

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);  // Should print "Queue is full. Cannot enqueue"

        q.display();

        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Dequeued: " + q.dequeue());

        q.display();

        q.enqueue(60);
        q.display();

        scanner.close();
    }
}

