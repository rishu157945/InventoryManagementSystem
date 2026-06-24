package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderController {

    private List<Order> orderList;
    private Map<Integer,List<Order>> userIdVsOrder;

    public OrderController() {
        this.orderList = new ArrayList<>();
        userIdVsOrder = new HashMap<>();
    }

    public Order placeOrder(User user , Warehouse warehouse) {
        Order order = new Order(user,warehouse);
        orderList.add(order);
        List<Order>orders = userIdVsOrder.getOrDefault(user.getUserId(),new ArrayList<>());
        orders.add(order);
        userIdVsOrder.put(user.getUserId(),orders);
        System.out.println("Order place : " + this.toString());
        return order;
    }

    @Override
    public String toString() {
        return "OrderController{" +
                "orderList=" + orderList +
                ", userIdVsOrder=" + userIdVsOrder +
                '}';
    }
}
