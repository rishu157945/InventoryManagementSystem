package org.example;

import java.util.List;

public class ProductDeliverySystem {

    UserController userController;
    WarehouseController warehouseController;
    OrderController orderController;

    ProductDeliverySystem(List<User> userList, List<Warehouse> warehouseList){
        userController = new UserController(userList);
        warehouseController = new WarehouseController(warehouseList , null);
        orderController = new OrderController();
    }

    //get user object
    public User getUser(int userId){
        return userController.getUser(userId);
    }

    //get warehouse
    public Warehouse getWarehouse(WarehouseSelectionStrategy warehouseSelectionStrategy){
        return warehouseController.selectWarehouse(warehouseSelectionStrategy);

    }

    //get inventory
    public Inventory getInventory(Warehouse warehouse){
        return warehouse.getInventory();

    }

    //add product to cart
    public void addProductToCart(User user, ProductCategory product, int count){
        System.out.println("User :" + user.getUserId() + " added product " + product.getCategoryName() + " quantity : " + count);
        Cart cart = user.getCart();
        cart.addItemToCart(product.getCategoryId(),count);

    }

    //place order
    public Order placeOrder(User user, Warehouse warehouse){
        return orderController.placeOrder(user,warehouse);
    }

    public void checkout(Order order){
        order.checkout();
    }

}
