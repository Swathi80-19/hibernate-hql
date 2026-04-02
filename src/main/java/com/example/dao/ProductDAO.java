package com.example.dao;

import com.example.model.Product;
import com.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ProductDAO {

    // INSERT
    public void save(Product p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.save(p);
        s.getTransaction().commit();
        s.close();
    }

    // 🔹 SORT BY PRICE ASC
    public void sortByPriceAsc() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery("from Product order by price asc", Product.class).list();
        list.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));
        s.close();
    }

    // 🔹 SORT BY PRICE DESC
    public void sortByPriceDesc() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery("from Product order by price desc", Product.class).list();
        list.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));
        s.close();
    }

    // 🔹 SORT BY QUANTITY
    public void sortByQuantity() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery("from Product order by quantity desc", Product.class).list();
        list.forEach(p -> System.out.println(p.getName() + " " + p.getQuantity()));
        s.close();
    }

    // 🔹 PAGINATION
    public void paginate(int start, int size) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery("from Product", Product.class)
                .setFirstResult(start)
                .setMaxResults(size)
                .list();

        list.forEach(p -> System.out.println(p.getName()));
        s.close();
    }

    // 🔹 COUNT ALL
    public void countProducts() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Long count = s.createQuery("select count(*) from Product", Long.class).uniqueResult();
        System.out.println("Total Products: " + count);
        s.close();
    }

    // 🔹 COUNT WHERE quantity > 0
    public void countAvailable() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Long count = s.createQuery("select count(*) from Product where quantity > 0", Long.class).uniqueResult();
        System.out.println("Available Products: " + count);
        s.close();
    }

    // 🔹 MIN MAX PRICE
    public void minMaxPrice() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Object[] result = (Object[]) s.createQuery("select min(price), max(price) from Product").uniqueResult();
        System.out.println("Min Price: " + result[0] + " Max Price: " + result[1]);
        s.close();
    }

    // 🔹 GROUP BY DESCRIPTION
    public void groupByDescription() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Object[]> list = s.createQuery(
                "select description, count(*) from Product group by description"
        ).list();

        for (Object[] row : list) {
            System.out.println(row[0] + " -> " + row[1]);
        }
        s.close();
    }

    // 🔹 PRICE RANGE
    public void priceRange(double min, double max) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery(
                "from Product where price between :min and :max", Product.class)
                .setParameter("min", min)
                .setParameter("max", max)
                .list();

        list.forEach(p -> System.out.println(p.getName()));
        s.close();
    }

    // 🔹 LIKE - STARTS WITH
    public void nameStartsWith(String prefix) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery(
                "from Product where name like :p", Product.class)
                .setParameter("p", prefix + "%")
                .list();

        list.forEach(p -> System.out.println(p.getName()));
        s.close();
    }

    // 🔹 LIKE - ENDS WITH
    public void nameEndsWith(String suffix) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery(
                "from Product where name like :p", Product.class)
                .setParameter("p", "%" + suffix)
                .list();

        list.forEach(p -> System.out.println(p.getName()));
        s.close();
    }

    // 🔹 LIKE - CONTAINS
    public void nameContains(String text) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = s.createQuery(
                "from Product where name like :p", Product.class)
                .setParameter("p", "%" + text + "%")
                .list();

        list.forEach(p -> System.out.println(p.getName()));
        s.close();
    }
}