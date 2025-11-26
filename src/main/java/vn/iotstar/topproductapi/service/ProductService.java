package vn.iotstar.topproductapi.service;

import vn.iotstar.topproductapi.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> getProductsByCategory(Long categoryId);

    List<Product> getTop10BestSellingProducts();

    List<Product> getTop10NewestProductsWithin7Days();
}
