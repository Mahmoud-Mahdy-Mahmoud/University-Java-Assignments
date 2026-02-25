/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tist;

/**
 *
 * @author Mahmoud
 */
public class QueueClass {

    private int size;
    private int[] arr;
    private int front;
    private int rear;
    private int nItems;

    public QueueClass(int s) {
        size = s;
        arr = new int[size];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    public void insert(int value) {
        if (rear == size - 1) {
            rear = -1;
        }
        arr[++rear] = value;
        nItems++;
    }

    public int remove() {
        int temp = arr[front++];
        if (front == size) {
            front = 0;
        }
        nItems--;
        return temp;
    }

    public int peek() {
        return arr[front];
    }

    public boolean isEmpty() {
        return nItems == 0;
    }

    public boolean isFull() {
        return nItems == size;
    }

    public int size() {
        return nItems;
    }
}
