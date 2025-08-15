package conn.example;

import java.util.EmptyStackException;

public class StackUsingArray {
    private int[] stackArray;
    private int top;

    public StackUsingArray(int maxsize) {
        stackArray = new int[maxsize];
        top = -1;
    }
    //stack operation
    //size of the array
    public int size(){
        return top+1;
    }
    //check whether stack is full
    public boolean isEmpty(){
        return (top == -1);
    }
    //check whether stack is empty
    public boolean isFull(){
        return (top==stackArray.length-1);
    }
    //push element
    public void push(int value){
        if(isFull()){
            System.out.println("Stack Full called overflow");
            return;
        }
        top=top+1;
        stackArray[top]=value;
    }
    //pop element
    public int pop(){
        int x=0;
        if(isEmpty()){
            System.out.println("Stack Empty called overflow");
            throw  new EmptyStackException();
        }
        x=stackArray[top];
        top=top-1;
        return x;
    }
    //peel element
    public int peek(){
        int x=0;
        if(isEmpty()){
            System.out.println("Stack Empty called overflow");
            throw  new EmptyStackException();
        }
        x=stackArray[top];
        return x;
    }
    //display
    public void display(){
        if(isFull()){
            System.out.println("Stack Full called overflow");
            return;
        }
        System.out.println("stack contents");
        for(int i=top;i>=0;i--){
            System.out.println(stackArray[i]);
            System.out.println();
        }
    }
}
