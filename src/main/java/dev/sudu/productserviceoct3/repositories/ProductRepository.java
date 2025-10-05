package dev.sudu.productserviceoct3.repositories;

import dev.sudu.productserviceoct3.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByName(String name);

    Page<Product> findAllByCategory(Long categoryId, Pageable pageable);

    @Query("UPDATE Product p SET p.description = :description WHERE p.id = :productId")
    Product updateProductDescriptionById(String description, Long productId);

    Page<Product> findAllByCategory_Id(Long categoryId, Pageable pageable);
}
