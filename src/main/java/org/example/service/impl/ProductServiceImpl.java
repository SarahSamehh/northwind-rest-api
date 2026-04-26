package org.example.service.impl;


import org.example.dao.ProductDao;
import org.example.dao.impl.ProductDaoImpl;
import org.example.dto.ProductDTO;
import org.example.model.Product;
import org.example.service.ProductService;

import java.util.ArrayList;
import java.util.List;


public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao ;

    public ProductServiceImpl() {
        this.productDao = new ProductDaoImpl() ;
    }

    public void update(Integer id, ProductDTO p) {
        Product product = productDao.findById(id);
        if(product == null){
            throw new RuntimeException("Product not found");
        }
        if(p.getProductName() != null){
            product.setProductName(p.getProductName());
        }
        if(p.getQuantityPerUnit() != null){
            product.setProductCode(p.getProductCode());
        }
        if(p.getCategory() != null){
            product.setCategory(p.getCategory());
        }
        if(p.getSupplierIds() != null){
            product.setSupplierIds(p.getSupplierIds());
        }

        if(p.getStandardCost() != null){
            product.setStandardCost(p.getStandardCost());
        }

        if(p.getListPrice() != null){
            product.setListPrice(p.getListPrice());
        }

        if(p.getQuantityPerUnit() != null){
            product.setQuantityPerUnit(p.getQuantityPerUnit());
        }
        productDao.save(product);
    }
    public ProductDTO findById(Integer id) {
            Product product = productDao.findById(id);
            ProductDTO productDTO = new ProductDTO(product);
            return productDTO;
    }

    public List<ProductDTO> findAllProducts() {
        List<Product> products = productDao.findAllProducts();
        List<ProductDTO> productDTOList = new ArrayList<>();
        for(Product product : products){
            productDTOList.add(new ProductDTO(product));
        }
        return productDTOList;
    }

    public void delete(Integer id){
        productDao.delete(id);
    }

    public List<ProductDTO> findProductsByCategory(String categoryName){
        List<Product> products = productDao.findProductsByCategory(categoryName);
        List<ProductDTO> productDTOList = new ArrayList<>();
        for(Product product : products){
            productDTOList.add(new ProductDTO(product));
        }
        return productDTOList;
    }

    public ProductDTO create(ProductDTO p){
        Product product = new Product();
        if(p.getProductName() != null){
            product.setProductName(p.getProductName());
        }
        if(p.getQuantityPerUnit() != null){
            product.setProductCode(p.getProductCode());
        }
        if(p.getCategory() != null){
            product.setCategory(p.getCategory());
        }
        if(p.getSupplierIds() != null){
            product.setSupplierIds(p.getSupplierIds());
        }

        if(p.getStandardCost() != null){
            product.setStandardCost(p.getStandardCost());
        }

        if(p.getListPrice() != null){
            product.setListPrice(p.getListPrice());
        }

        if(p.getQuantityPerUnit() != null){
            product.setQuantityPerUnit(p.getQuantityPerUnit());
        }
        return new ProductDTO(product);

    }
}
