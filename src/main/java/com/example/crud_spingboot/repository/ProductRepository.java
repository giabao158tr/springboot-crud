package com.example.crud_spingboot.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.crud_spingboot.entity.Product;
public interface ProductRepository extends JpaRepository<Product, Long>{

}
