package main.java.ecommerce.service;

import main.java.ecommerce.dao.productDAO;
import main.java.ecommerce.model.product;

import java.util.List;

public class productservice {

    private productDAO productDAO = new productDAO();

    public List<product> getAllProducts() {
        return productDAO.getAllProducts();
    }
}
