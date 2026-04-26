package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.ProductDao;
import org.example.model.Product;

import java.util.List;

public class ProductDaoImpl implements ProductDao {
    private EntityManager em(){
        return EntityManagerContext.get();
    }


    @Override
    public void save(Product p) {
        em().persist(p);
    }

    @Override
    public Product findById(Integer id) {
        return em().find(Product.class, id);
    }

    @Override
    public void delete(Integer id) {
        em().remove(findById(id));
    }

    @Override
    public List<Product> findAllProducts() {
        List<Product> products = em().createQuery("SELECT p FROM Product p", Product.class).getResultList();
        return products;
    }

    @Override
    public List<Product> findProductsByOrder(Integer orderId) {
        List<Product> products = em().createQuery("SELECT d.product from OrderDetail d where d.id = :orderId", Product.class).setParameter("orderId", orderId).getResultList();
        return products;
    }

    @Override
    public List<Product> findProductsByCategory(String category) {
        List<Product> products = em().createQuery("SELECT p FROM Product p WHERE p.category = :category", Product.class).setParameter("category", category).getResultList();
        return products;
    }

    public Product getProductByName(String name) {
        Product product = em().createQuery("SELECT p FROM Product p WHERE p.productName = :name", Product.class).setParameter("name", name).getSingleResult();
        return product;
    }


}
