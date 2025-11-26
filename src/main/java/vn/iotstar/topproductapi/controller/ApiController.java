package vn.iotstar.topproductapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.topproductapi.entity.Category;
import vn.iotstar.topproductapi.entity.Product;
import vn.iotstar.topproductapi.model.ApiResponse;
import vn.iotstar.topproductapi.service.CategoryService;
import vn.iotstar.topproductapi.service.ProductService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final CategoryService categoryService;
    private final ProductService productService;

    public ApiController(CategoryService categoryService,
                         ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse> getAllCategories() {
        List<Category> categories = categoryService.findAll();
        ApiResponse response = new ApiResponse(true, "Danh sách tất cả danh mục", categories);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/categories/{categoryId}/products")
    public ResponseEntity<ApiResponse> getProductsByCategory(@PathVariable Long categoryId) {
        Optional<Category> categoryOpt = categoryService.findById(categoryId);
        if (categoryOpt.isEmpty()) {
            ApiResponse response = new ApiResponse(false,
                    "Không tìm thấy danh mục với id = " + categoryId, null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        List<Product> products = productService.getProductsByCategory(categoryId);
        ApiResponse response = new ApiResponse(true,
                "Danh sách sản phẩm thuộc danh mục id = " + categoryId, products);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/top-selling")
    public ResponseEntity<ApiResponse> getTop10BestSellingProducts() {
        List<Product> products = productService.getTop10BestSellingProducts();
        ApiResponse response = new ApiResponse(true,
                "Top 10 sản phẩm có số lượng bán nhiều nhất", products);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/newest-7-days")
    public ResponseEntity<ApiResponse> getTop10NewestProductsWithin7Days() {
        List<Product> products = productService.getTop10NewestProductsWithin7Days();
        ApiResponse response = new ApiResponse(true,
                "Top 10 sản phẩm được tạo trong vòng 7 ngày gần nhất", products);
        return ResponseEntity.ok(response);
    }
}
