import java.util.*;

public class Queue {
    int front, rear, size;
    int capacity;
    int[] arr;

    Queue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    // Enqueue operation
    void enqueue(int data) {
        if (size == capacity) {
            System.out.println("Queue is full");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = data;
        size++;
        System.out.println("Enqueued: " + data);
    }

    // Dequeue operation
    int dequeue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }
        int value = arr[front];
        front = (front + 1) % capacity;
        size--;
        return value;
    }

    void display() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue elements: ");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(arr[index] + " ");
        }
        System.out.println();
    }
}

 class QueueDemo {
    public static void main(String[] args) {
        Queue que = new Queue(10);

        que.enqueue(30);
        que.enqueue(10);
        int value = que.dequeue();
        System.out.println("Dequeued: " + value);

        que.enqueue(20);
        value = que.dequeue();
        System.out.println("Dequeued: " + value);

        que.enqueue(40);
        que.enqueue(60);

        value = que.dequeue();
        System.out.println("Dequeued: " + value);

        value = que.dequeue();
        System.out.println("Dequeued: " + value);

        que.display();
    }
}
