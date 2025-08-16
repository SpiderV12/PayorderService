package com.ultrastore.Payandinventory.Repository;
import com.ultrastore.Payandinventory.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProudctReop extends  JpaRepository<Product, Integer> {


}
