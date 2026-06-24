package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Inventory {

    private List<ProductCategory> categoryList;

    public Inventory() {
        categoryList = new ArrayList<>();
    }

    public void addCategory(int categoryId, String categoryName, double amount) {
        ProductCategory category = new ProductCategory();
        category.setCategoryId(categoryId);
        category.setCategoryName(categoryName);
        category.setAmount(amount);
        categoryList.add(category);
    }

    public void addProduct(Product product, int categoryId) {
        ProductCategory productCategory = categoryList.stream().filter(category -> category.getCategoryId() == categoryId).findFirst().orElseThrow(() -> new RuntimeException("no such category found"));
        productCategory.addProduct(product);
    }

    public void removeItems(Map<Integer,Integer> productCategoryAndCountMap) {
        for (Integer categoryId : productCategoryAndCountMap.keySet()) {
            ProductCategory category = getProductCategory(categoryId);
            category.deleteProduct(productCategoryAndCountMap.get(categoryId));
        }
    }

    private ProductCategory getProductCategory(Integer categoryId) {

        return categoryList.stream().filter(category -> category.getCategoryId() == categoryId).findFirst().orElseThrow(() -> new RuntimeException("no such category found"));
    }

    public List<ProductCategory> getCategoryList() {
        return categoryList;
    }

    public void setCategoryList(List<ProductCategory> categoryList) {
        this.categoryList = categoryList;
    }
}
