package com.example;

import com.example.dao.ProductDAO;
import com.example.model.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT DATA
        dao.save(new Product("Laptop", "Electronics", 80000, 10));
        dao.save(new Product("Phone", "Electronics", 20000, 5));
        dao.save(new Product("Mouse", "Electronics", 500, 20));
        dao.save(new Product("Keyboard", "Electronics", 1500, 15));
        dao.save(new Product("Charger", "Accessories", 800, 25));
        dao.save(new Product("Tablet", "Electronics", 30000, 8));
        dao.save(new Product("Headphones", "Accessories", 2000, 12));

        System.out.println("----- SORT BY PRICE ASC -----");
        dao.sortByPriceAsc();

        System.out.println("----- SORT BY PRICE DESC -----");
        dao.sortByPriceDesc();

        System.out.println("----- SORT BY QUANTITY -----");
        dao.sortByQuantity();

        System.out.println("----- PAGINATION -----");
        dao.paginate(0, 3);
        dao.paginate(3, 3);

        System.out.println("----- COUNT -----");
        dao.countProducts();
        dao.countAvailable();

        System.out.println("----- MIN MAX PRICE -----");
        dao.minMaxPrice();

        System.out.println("----- GROUP BY -----");
        dao.groupByDescription();

        System.out.println("----- PRICE RANGE -----");
        dao.priceRange(500, 20000);

        System.out.println("----- LIKE QUERIES -----");
        dao.nameStartsWith("P");
        dao.nameEndsWith("e");
        dao.nameContains("one");
    }
}