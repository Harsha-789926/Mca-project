package main.java.ecommerce.controller;

import main.java.ecommerce.service.productservice;
import main.java.ecommerce.model.product;

import java.util.List;

public class productcontroller {

    private productservice productService = new productservice();

    public void showAllProducts() {
        List<product> products = productService.getAllProducts();

        for (product p : products) {
            System.out.println(
                p.getId() + " | " +
                p.getName() + " | Rs " +
                p.getPrice()
            );
        }
    }
}
