package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductCategory {

    private int categoryId;
    private String categoryName;
    private List<Product> productList;
    private double amount;

    public ProductCategory() {
        productList = new ArrayList<>();
    }

    public void deleteProduct(int counts) {
        for (int i = 0; i < counts; i++) {
            productList.remove(0);
        }
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void addProduct(Product product) {
        productList.add(product);
    }
}
