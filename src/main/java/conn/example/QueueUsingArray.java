package conn.example;

import java.util.NoSuchElementException;

public class QueueUsingArray {
    private int[] queueArray;
    private int front;
    private int rear;

    public QueueUsingArray(int maxSize) {
        queueArray = new int[maxSize];
        front = -1;
        rear = -1;
    }

    //stack operation
    //check whether queue is full
    public boolean isFull() {
        return (rear == queueArray.length - 1);
    }

    //check whether stack is empty
    public boolean isEmpty() {
        return (front == -1 || front == rear+1);
    }
    public int size(){
        if(isEmpty())
            return 0;
        else
            return rear-front+1;
    }
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;

        }
         if(front==-1) {
             front = 0;
             rear = 0;
         }
           else
               rear=rear+1;
           queueArray[rear]=value;
         }

    public int dequeue(){
        int value;
        if(isEmpty()){
            System.out.println("Queue is empty");
            throw  new NoSuchElementException("queue is empty");
        }
        value=queueArray[front];
        front=front+1;
        return value;
    }
    public int peek(){
        int value;
        if(isEmpty()){
            System.out.println("Queue is empty");
            throw  new NoSuchElementException("queue is empty");
        }
        return queueArray[front];

    }
    public void display(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("queue contents:");
        for(int i=front;i<=rear;i++){
            System.out.print(queueArray[i]);
        }
    }
}
