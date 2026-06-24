package org.example;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private Map<Integer,Integer> productCategoryAndCountMap;

    public Cart() {
        productCategoryAndCountMap = new HashMap<>();
    }

    public void addItemToCart(int categoryId, int count) {
        productCategoryAndCountMap.put(categoryId,productCategoryAndCountMap.getOrDefault(categoryId,0)+count);
    }

    public void removeItemFromCart(int categoryId, int count) {
        if (!productCategoryAndCountMap.containsKey(categoryId)) return;
        productCategoryAndCountMap.put(categoryId,productCategoryAndCountMap.get(categoryId)-1);
        if (productCategoryAndCountMap.get(categoryId) == 0) productCategoryAndCountMap.remove(categoryId);
    }

    public void emptyCart() {
        productCategoryAndCountMap.clear();
    }

    public Map<Integer, Integer> getCartItems() {
        return productCategoryAndCountMap;
    }
}
