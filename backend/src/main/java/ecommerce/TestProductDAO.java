package main.java.ecommerce;

import main.java.ecommerce.dao.productDAO;
import main.java.ecommerce.model.product;

import java.util.List;

public class TestProductDAO {

    public static void main(String[] args) {
        productDAO dao = new productDAO();
        List<product> products = dao.getAllProducts();

        for (product p : products) {
            System.out.println(
                p.getId() + " | " +
                p.getName() + " | " +
                p.getPrice()
            );
        }
    }
}
