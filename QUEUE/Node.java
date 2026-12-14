package QUEUE;

public class Node<T> {
private Node<T> next;
private T element;

public Node(T element){
    this.next=null;
    this.element=element;

    }
public Node(){
    this.next=null;
    this.element=null;
    }

public  Node<T> getNext() {return next;}

    public void setNext(Node<T>next){this.next=next;}

    public T getElement(){return element;}

    public void setElement(T element){this.element=element;}

public static void main(String[] args) {
    Node<String> n1 = new Node<>("A");
    Node<String> n2 = new Node<>("B");
    n1.setNext(n2);
    System.out.println(n1.getElement() + " -> " + n1.getNext().getElement());
}
}
