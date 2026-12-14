package QUEUE;

public class Main {
    public static void main(String[] args) {
    LinkedQueue<Order> order=new LinkedQueue<>();
    order.enqueue(new Order(1,"sucdi","bariis",6.4));
    order.enqueue(new Order(2,"najma","shuwarma",7.0));
    order.enqueue(new Order(3,"farax","pizza",4.0));
        System.out.println("All Orders:"+order.size());
        //display orders
        System.out.println("display order:");
        order.display();


        System.out.println("--");
        System.out.println("first order:");
        System.out.println(order.first());
        System.out.println("---");

        System.out.println("processed order:");
        System.out.println(order.dequeue());
        System.out.println("------");

        System.out.println("remining orders:");
        System.out.println(order.size());

        System.out.println("-------");
        System.out.println("next process");
        System.out.println(order.first());

        System.out.println("------");
        System.out.println("last order");
        System.out.println(order.last());

        System.out.println();
        System.out.println("clear Orders:");
        order.clear();


        System.out.println("----------");
        System.out.println("remaining orders:");
        System.out.println(order.size());


    }
}
