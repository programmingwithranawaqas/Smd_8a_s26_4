package com.example.smd_8a_s26_4;

public class Order {
    String orderNum;
    String orderDetail;

    public Order() {
    }

    public Order(String orderNum, String orderDetail) {
        this.orderNum = orderNum;
        this.orderDetail = orderDetail;
    }

    public String getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(String orderNum) {
        this.orderNum = orderNum;
    }

    public String getOrderDetail() {
        return orderDetail;
    }

    public void setOrderDetail(String orderDetail) {
        this.orderDetail = orderDetail;
    }
}
