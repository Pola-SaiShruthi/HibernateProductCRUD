package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        dao.insertProduct(new Product("Laptop", "Gaming", 75000, 5));
        dao.insertProduct(new Product("Mouse", "Wireless", 800, 20));
        dao.insertProduct(new Product("Keyboard", "Mechanical", 2500, 10));

        System.out.println(dao.getProduct(1));

        dao.updateProduct(1, 70000, 8);

        dao.deleteProduct(3);
    }
}