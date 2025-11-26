package vn.iotstar.topproductapi;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import vn.iotstar.topproductapi.entity.Category;
import vn.iotstar.topproductapi.entity.Product;
import vn.iotstar.topproductapi.repository.CategoryRepository;
import vn.iotstar.topproductapi.repository.ProductRepository;

import java.time.LocalDateTime;

@SpringBootApplication
public class TopProductsApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TopProductsApiApplication.class, args);
    }

    @Bean
    CommandLineRunner initSampleData(CategoryRepository categoryRepository,
                                     ProductRepository productRepository) {
        return args -> {
            if (categoryRepository.count() > 0) {
                return;
            }

            Category phone = new Category(null, "Điện thoại", "phone.png");
            Category laptop = new Category(null, "Laptop", "laptop.png");
            Category accessory = new Category(null, "Phụ kiện", "accessory.png");

            categoryRepository.save(phone);
            categoryRepository.save(laptop);
            categoryRepository.save(accessory);

            LocalDateTime now = LocalDateTime.now();

            productRepository.save(new Product(null, "iPhone 16 Pro", 50, 29990000.0,
                    "iphone16pro.png", "iPhone 16 Pro mới nhất", 0.1,
                    now.minusDays(1), (short) 1, 120, phone));

            productRepository.save(new Product(null, "Samsung Galaxy S24", 40, 21990000.0,
                    "s24.png", "Samsung Galaxy S24 chính hãng", 0.15,
                    now.minusDays(3), (short) 1, 90, phone));

            productRepository.save(new Product(null, "MacBook Air M3", 30, 32990000.0,
                    "mba-m3.png", "MacBook Air M3 2024", 0.05,
                    now.minusDays(5), (short) 1, 60, laptop));

            productRepository.save(new Product(null, "Chuột Logitech G Pro", 70, 1499000.0,
                    "gpro.png", "Chuột gaming Logitech G Pro", 0.2,
                    now.minusDays(2), (short) 1, 150, accessory));

            productRepository.save(new Product(null, "Tai nghe AirPods Pro 2", 80, 5990000.0,
                    "airpodspro2.png", "Tai nghe AirPods Pro 2", 0.1,
                    now.minusDays(15), (short) 1, 200, accessory));

            productRepository.save(new Product(null, "Laptop Dell XPS 13", 20, 38990000.0,
                    "xps13.png", "Laptop Dell XPS 13", 0.07,
                    now.minusDays(20), (short) 1, 75, laptop));

            productRepository.save(new Product(null, "iPhone 15", 60, 19990000.0,
                    "iphone15.png", "iPhone 15 128GB", 0.05,
                    now.minusDays(10), (short) 1, 180, phone));

            productRepository.save(new Product(null, "Ốp lưng iPhone 16", 200, 199000.0,
                    "case-iphone16.png", "Ốp lưng iPhone 16", 0.3,
                    now.minusDays(4), (short) 1, 220, accessory));

            productRepository.save(new Product(null, "Cáp sạc USB-C 1m", 300, 99000.0,
                    "cable-usbc.png", "Cáp sạc USB-C 1m", 0.25,
                    now.minusDays(6), (short) 1, 310, accessory));

            productRepository.save(new Product(null, "Bàn phím cơ Keychron K2", 35, 2499000.0,
                    "keychron-k2.png", "Bàn phím cơ Keychron K2", 0.12,
                    now.minusDays(8), (short) 1, 95, accessory));

            productRepository.save(new Product(null, "Chuột không dây Logitech M331", 90, 399000.0,
                    "m331.png", "Chuột không dây Logitech M331", 0.18,
                    now.minusDays(12), (short) 1, 130, accessory));

            productRepository.save(new Product(null, "Laptop Asus TUF Gaming", 25, 28990000.0,
                    "asus-tuf.png", "Laptop Asus TUF Gaming", 0.08,
                    now.minusDays(30), (short) 1, 85, laptop));
        };
    }
}
