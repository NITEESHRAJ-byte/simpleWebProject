package com.telusko.simpleWebApplication.service;

import com.telusko.simpleWebApplication.model.Products;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    List<Products> products = new ArrayList<>(Arrays.asList(new Products(101,"Iphone",5000),
                            new Products(102,"Laptop",70000),
                            new Products(103,"Gimble",15000)));

    public List<Products> getProduct(){
        return products;
    }

    public Products getProductById(int prodId){
        return products.stream()
                .filter(p -> p.getProdId() == prodId)
                .findFirst().orElse(new Products(prodId,"No Item",0));
    }

    public void addProduct(Products prod){
        products.add(prod);
    }

    public void updateProduct(Products prod) {
        int index=0;
        for(int i=0;i<products.size();i++){
            if (products.get(i).getProdId() == prod.getProdId()){
                index = i;
            }
        }
        products.set(index,prod);
    }

    public void deleteProduct(int prodId) {
        int index=0;
        for(int i=0;i<products.size();i++){
            if (products.get(i).getProdId() == prodId){
                index = i;
            }
        }
        products.remove(index);
    }
}
