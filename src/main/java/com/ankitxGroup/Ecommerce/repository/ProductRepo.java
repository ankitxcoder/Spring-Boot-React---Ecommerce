package com.ankitxGroup.Ecommerce.repository;

import com.ankitxGroup.Ecommerce.models.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<ProductModel,Integer> {
}
