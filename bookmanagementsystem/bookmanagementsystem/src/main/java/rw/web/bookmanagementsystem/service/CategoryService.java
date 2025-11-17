package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.Category;
import rw.web.bookmanagementsystem.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(@NonNull CategoryRepository repository) {
        this.repository = repository;
    }

    // Create a new category
    public Category createCategory(@NonNull Category category) {
        return repository.save(category);
    }

    // Retrieve all categories
    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    // Retrieve a category by ID
    public Optional<Category> getCategoryById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update a category
    public Category updateCategory(@NonNull Long id, @NonNull Category updated) {
        return repository.findById(id).map(category -> {
            category.setName(updated.getName());
            return repository.save(category);
        }).orElseThrow(() -> new RuntimeException("Category not found with id " + id));
    }

    // Delete a category
    public boolean deleteCategory(@NonNull Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
