package main.java.ecommerce;

import main.java.ecommerce.service.productservice;
import main.java.ecommerce.model.product;

import java.util.List;

public class TestProductService {

    public static void main(String[] args) {
        productservice service = new productservice();
        List<product> products = service.getAllProducts();

        products.forEach(p ->
            System.out.println(p.getName() + " Rs." + p.getPrice())
        );
    }
}