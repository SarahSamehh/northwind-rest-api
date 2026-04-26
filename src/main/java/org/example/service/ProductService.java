package org.example.service;

import org.example.dto.ProductDTO;
import org.example.model.Product;

import java.util.List;

public interface ProductService {
    public void update(Integer Id, ProductDTO productDTO);
    public ProductDTO findById(Integer id);
    public void delete(Integer id);
    public List<ProductDTO> findAllProducts();
    public List<ProductDTO> findProductsByCategory(String categoryName);
    public ProductDTO create(ProductDTO productDTO);
}
