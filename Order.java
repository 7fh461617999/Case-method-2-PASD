public class Order {
    int orderCode;
    String orderName;
    int price;
    
    Order next;
    Order prev;
    

    public Order(int orderCode, String orderName, int price) {
        this.orderCode = orderCode;
        this.orderName = orderName;
        this.price = price;
    }
}