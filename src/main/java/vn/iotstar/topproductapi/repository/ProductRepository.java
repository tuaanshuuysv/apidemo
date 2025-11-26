package vn.iotstar.topproductapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iotstar.topproductapi.entity.Product;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory_Id(Long categoryId);

    List<Product> findTop10ByOrderBySoldQuantityDesc();

    List<Product> findTop10ByCreateDateGreaterThanEqualOrderByCreateDateDesc(LocalDateTime fromDate);
}
