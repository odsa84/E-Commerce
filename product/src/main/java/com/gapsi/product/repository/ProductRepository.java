package com.gapsi.product.repository;

import com.gapsi.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	@Query("SELECT P FROM Product p WHERE " +
		"LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		"LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Product> searchByKeyword(@Param("keyword") String keyword);
}
