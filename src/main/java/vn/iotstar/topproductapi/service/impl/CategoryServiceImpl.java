package vn.iotstar.topproductapi.service.impl;

import org.springframework.stereotype.Service;
import vn.iotstar.topproductapi.entity.Category;
import vn.iotstar.topproductapi.repository.CategoryRepository;
import vn.iotstar.topproductapi.service.CategoryService;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }
}
