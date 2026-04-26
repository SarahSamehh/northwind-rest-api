package org.example.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.dto.ProductDTO;
import org.example.service.ProductService;
import org.example.service.impl.ProductServiceImpl;

import java.util.List;

@Path("/products")

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductController {
    private ProductService productService;
    public ProductController() {
        this.productService = new ProductServiceImpl();
    }

//    @GET
//    public List<ProductDTO> findAllProducts(){
//        List<ProductDTO> products = productService.findAllProducts();
//        return products;
//    }

    @PUT
    @Path("/{id}")
    public void update(@PathParam("id") Integer id,ProductDTO productDTO){
        productService.update(id,productDTO);
    }

    @GET
    @Path("/{id}")
    public ProductDTO findById(@PathParam("id") Integer id){
        return productService.findById(id);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Integer id){
        productService.delete(id);
    }

    @GET
    public List<ProductDTO> findProductsByCategory(@QueryParam("category")String categoryName){
        return productService.findProductsByCategory(categoryName);
    }
}
