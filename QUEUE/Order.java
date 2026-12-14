package QUEUE;

public class Order {
    private int orderid;
    private String customerName,food;
    private double price;

    public Order(int orderid, String customername, String food, double price){
        this.orderid =orderid;
        this.customerName =customername;
        this.food=food;
        this.price=price;
    }
    public int getOrderid(){return orderid;}
    public void setOrderid(int Orderid){this.orderid =Orderid;}
    public String getCustomerName(){return customerName;}
    public void setCustomerName(String customerName){this.customerName = customerName;}
    public String getFood(){return food;}
    public void setFood(String food){this.food=food;}
     public double getPrice(){return price;}
    public void setPrice(double price){this.price=price;}


    @Override
    public String toString(){return "Order["+ orderid +" "+ customerName + " " + food + " "+price+"]";}

public static void main(String[] args) {
    Order o = new Order(1, "sucdi", "bariis", 6.4);
    System.out.println(o);
}}
