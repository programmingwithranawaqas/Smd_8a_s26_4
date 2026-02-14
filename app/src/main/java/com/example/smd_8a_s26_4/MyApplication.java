package com.example.smd_8a_s26_4;

import android.app.Application;

import java.util.ArrayList;

public class MyApplication extends Application {
    public static ArrayList<Order> orders;

    @Override
    public void onCreate() {
        super.onCreate();
        orders = new ArrayList<>();
        orders.add(new Order("Order #. 1", "Order Detail #. 1"));
        orders.add(new Order("Order #. 2", "Order Detail #. 2"));
        orders.add(new Order("Order #. 3", "Order Detail #. 3"));
        orders.add(new Order("Order #. 4", "Order Detail #. 4"));
        orders.add(new Order("Order #. 5", "Order Detail #. 5"));

    }
}
