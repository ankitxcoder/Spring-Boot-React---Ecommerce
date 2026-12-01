package com.ankitxGroup.Ecommerce.Services;

import com.ankitxGroup.Ecommerce.models.ProductModel;
import com.ankitxGroup.Ecommerce.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;
    public List<ProductModel> getAllProduct(){
        return productRepo.findAll();
    }
}
