package com.seda.context;
import java.util.LinkedHashMap;
import java.util.Map;

public class ScenarioContext {
    private final Map<String, String> addedProducts = new LinkedHashMap<>();

    public void addProduct(String name, String price){
         addedProducts.put(name, price);
    }

    public Map<String, String> getAddedProducts(){
        return addedProducts;
    }
}
