/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tist;

/**
 *
 * @author Mahmoud
 */
public class Tist {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        StackClass obj = new StackClass(3);
        obj.push(5);
        obj.push(10);
        obj.push(15);
        System.out.println(obj.pop());
        System.out.println(obj.peek());
        System.out.println(obj.isEmpty());
        System.out.println(obj.isFull());
        QueueClass o = new QueueClass(3);
        o.insert(5);
        o.insert(10);
        o.insert(15);
        System.out.println(o.remove());
        System.out.println(o.peek());
        System.out.println(o.isEmpty());
        System.out.println(o.isFull());
        System.out.println(o.size());
    }

}
