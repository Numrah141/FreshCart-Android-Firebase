package com.example.groceryapp_project.models;

public class MyOrdersModel {
    String currentDate;
    String currentTime;
    int totalAmount;
    String orderId;

    public MyOrdersModel() {
    }

    public MyOrdersModel(String currentDate, String currentTime, int totalAmount, String orderId) {
        this.currentDate = currentDate;
        this.currentTime = currentTime;
        this.totalAmount = totalAmount;
        this.orderId = orderId;
    }

    public String getCurrentDate() {
        return currentDate;
    }

    public void setCurrentDate(String currentDate) {
        this.currentDate = currentDate;
    }

    public String getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(String currentTime) {
        this.currentTime = currentTime;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
