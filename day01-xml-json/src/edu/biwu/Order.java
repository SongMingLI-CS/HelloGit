package edu.biwu;

public class Order {
    private String OrderSn;
//订单编号
    private String subject;
//订单描述
    private Integer quantity;
//订单中商品数量
    public Order(String orderSn, String subject, Integer quantity) {
        OrderSn = orderSn;
        this.subject = subject;
        this.quantity = quantity;
    }

    public Order() {
    }

    public String getOrderSn() {
        return OrderSn;
    }

    public void setOrderSn(String orderSn) {
        OrderSn = orderSn;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
