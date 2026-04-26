package org.example.dao;

import org.example.model.Product;

import java.util.List;

public interface ProductDao {
    public void save(Product p);
    public Product findById(Integer id);
    public void delete(Integer id);
    public List<Product> findAllProducts();
    public List<Product> findProductsByOrder(Integer orderId);
    public List<Product> findProductsByCategory(String category);
    public Product getProductByName(String name);
}
