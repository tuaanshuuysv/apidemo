package vn.iotstar.topproductapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iotstar.topproductapi.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
