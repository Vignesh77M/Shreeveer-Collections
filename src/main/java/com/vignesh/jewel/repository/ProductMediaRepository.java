package com.vignesh.jewel.repository;

import com.vignesh.jewel.model.ProductMedia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface ProductMediaRepository
        extends JpaRepository<ProductMedia, Long> {
    List<ProductMedia> findByProductId(Long productId);
}