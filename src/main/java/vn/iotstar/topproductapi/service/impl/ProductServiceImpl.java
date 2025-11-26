package vn.iotstar.topproductapi.service.impl;

import org.springframework.stereotype.Service;
import vn.iotstar.topproductapi.entity.Product;
import vn.iotstar.topproductapi.repository.ProductRepository;
import vn.iotstar.topproductapi.service.ProductService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategory_Id(categoryId);
    }

    @Override
    public List<Product> getTop10BestSellingProducts() {
        return productRepository.findTop10ByOrderBySoldQuantityDesc();
    }

    @Override
    public List<Product> getTop10NewestProductsWithin7Days() {
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);
        return productRepository.findTop10ByCreateDateGreaterThanEqualOrderByCreateDateDesc(sevenDaysAgo);
    }
}
