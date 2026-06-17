package org.ictkerala.pack;

public class Order {

    int orderId;
    int productId;
    int userId;
    int quantity;
    double totalPrice;

    public Order( int userId ,int productId, int quantity,  double totalPrice)
    {


        this.userId=userId;
        this.productId = productId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;


    }







    public int getuserId() {return userId;}


    public int getProductId() {
        return productId;
    }
    

    public int getQuantity() {
        return quantity;
    }


    public double getTotalPrice() {
        return totalPrice;
    }

}
