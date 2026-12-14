package QUEUE;

public class LinkedQueue<T>{
    private Node<T>Head,tail;
    private int count;

    LinkedQueue(){
        Head=null;
        tail=null;
        count=0;
    }
    //operations
    //enqueue
    public void enqueue(T element){
        Node<T> node=new Node<>(element);
        if(isEmpty()){
            Head=node;
            tail=node;

        }
        else {
            tail.setNext(node);
            tail=node;
        }
        count++;
    }
    //dequeue
    public T dequeue(){
        if(isEmpty())
            return null;
         T removed=Head.getElement();
         Head=Head.getNext();
         count--;
         if(isEmpty())
             tail=null;
         return removed;

    }
    //firs element
    public T first(){
        if(isEmpty())
            return null;
        return Head.getElement();

    }
    //last element
    public T last(){
        if(isEmpty())
            return null;
        return tail.getElement();

    }
    //isEmpty
    public boolean isEmpty(){return count==0;}
    //size
    public int size(){return count;}
    //display
    public void display(){
        if ( isEmpty())
            return;
        Node<T>currentAddress=Head;
        while (currentAddress !=null){
            System.out.println(currentAddress.getElement());
            currentAddress=currentAddress.getNext();
        }
    }
    //clear
    public void clear(){
        Head=null;
        tail=null;
        count=0;
        System.out.println("cleared!");
    }
    public static void main(String[] args) {
        LinkedQueue<String> q = new LinkedQueue<>();
        q.enqueue("A");
        q.enqueue("B");
        q.display();
        System.out.println("size: " + q.size());
}}
