public class circularqueue{
    private static final int MAX_SIZE = 5;  // Maximum size of the queue
    private int[] arr;  // Array to store queue elements
    private int front;  // Front index
    private int rear;   // Rear index

    // Constructor to initialize the queue
    public circularqueue() {
        arr = new int[MAX_SIZE];
        front = -1;
        rear = -1;
    }

    // Function to check if the queue is empty
    public boolean isEmpty() {
        return front == -1;
    }

    // Function to check if the queue is full
    public boolean isFull() {
        return rear == MAX_SIZE - 1;
    }

    // Function to enqueue an element
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full! Cannot enqueue " + value);
        } else {
            if (front == -1) {  // First element to enqueue
                front = 0;
            }
            rear++;
            arr[rear] = value;
            System.out.println("Enqueued: " + value);
        }
    }

    // Function to dequeue an element
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Cannot dequeue.");
            return -1;  // Indicating queue is empty
        } else {
            int dequeuedValue = arr[front];
            front++;
            if (front > rear) {
                front = rear = -1;  // Reset queue if it's empty after dequeue
            }
            return dequeuedValue;
        }
    }

    // Function to peek at the front element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Cannot peek.");
            return -1;  // Indicating queue is empty
        } else {
            return arr[front];
        }
    }

    // Function to display the elements in the queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        circularqueue queue = new circularqueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        queue.display();

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());

        queue.display();

        System.out.println("Peek: " + queue.peek());
    }
}
//                                          circular 
// public class CircularQueue {
//     private static final int MAX_SIZE = 5;  // Maximum size of the queue
//     private int[] arr;  // Array to store queue elements
//     private int front;  // Front index
//     private int rear;   // Rear index

//     // Constructor to initialize the queue
//     public CircularQueue() {
//         arr = new int[MAX_SIZE];
//         front = -1;
//         rear = -1;
//     }

//     // Function to check if the queue is empty
//     public boolean isEmpty() {
//         return front == -1;
//     }

//     // Function to check if the queue is full
//     public boolean isFull() {
//         return (rear + 1) % MAX_SIZE == front;
//     }

//     // Function to enqueue an element
//     public void enqueue(int value) {
//         if (isFull()) {
//             System.out.println("Queue is full! Cannot enqueue " + value);
//         } else {
//             if (front == -1) {  // First element to enqueue
//                 front = 0;
//             }
//             rear = (rear + 1) % MAX_SIZE;  // Move rear to the next position (circularly)
//             arr[rear] = value;
//             System.out.println("Enqueued: " + value);
//         }
//     }

//     // Function to dequeue an element
//     public int dequeue() {
//         if (isEmpty()) {
//             System.out.println("Queue is empty! Cannot dequeue.");
//             return -1;  // Indicating queue is empty
//         } else {
//             int dequeuedValue = arr[front];
//             if (front == rear) {  // Only one element was in the queue
//                 front = rear = -1;  // Reset the queue
//             } else {
//                 front = (front + 1) % MAX_SIZE;  // Move front to the next position (circularly)
//             }
//             return dequeuedValue;
//         }
//     }

//     // Function to peek at the front element
//     public int peek() {
//         if (isEmpty()) {
//             System.out.println("Queue is empty! Cannot peek.");
//             return -1;
//         } else {
//             return arr[front];
//         }
//     }

//     // Function to display the elements in the queue
//     public void display() {
//         if (isEmpty()) {
//             System.out.println("Queue is empty!");
//         } else {
//             int i = front;
//             System.out.print("Queue elements: ");
//             while (i != rear) {
//                 System.out.print(arr[i] + " ");
//                 i = (i + 1) % MAX_SIZE;
//             }
//             System.out.println(arr[rear]);  // Print the rear element
//         }
//     }

//     public static void main(String[] args) {
//         CircularQueue queue = new CircularQueue();

//         queue.enqueue(10);
//         queue.enqueue(20);
//         queue.enqueue(30);
//         queue.enqueue(40);
//         queue.enqueue(50);

//         queue.display();

//         System.out.println("Dequeued: " + queue.dequeue());
//         System.out.println("Dequeued: " + queue.dequeue());

//         queue.display();

//         queue.enqueue(60);
//         queue.enqueue(70);

//         queue.display();

//         System.out.println("Peek: " + queue.peek());
//     }
// }
