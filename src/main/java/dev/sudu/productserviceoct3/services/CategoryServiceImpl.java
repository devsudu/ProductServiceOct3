package dev.sudu.productserviceoct3.services;

import dev.sudu.productserviceoct3.commons.AuthCommons;
import dev.sudu.productserviceoct3.models.Category;
import dev.sudu.productserviceoct3.repositories.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.naming.AuthenticationException;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private CategoryRepository categoryRepository;
    private AuthCommons authCommons;

    @Override
    public Category createCategory(String token, String name) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        List<Category> categoryList = getCategoryByName(name);
        return categoryRepository.save(Category.builder().setName(name).build());
    }

    @Override
    public Category updateCategoryNameById(String token, Long categoryId, String name) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        List<Category> categoryList = getCategoryListByName(name);
        if(categoryList.size() > 1) {
            throw new IllegalArgumentException("Category with name "+name+" exists more than once");
        }

        Category category = findCategoryById(categoryId);
        category.setName(name);
        return categoryRepository.save(category);
    }

    @Override
    public Category getCategoryById(String token, Long categoryId) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        return findCategoryById(categoryId);
    }

    @Override
    public Category deleteCategoryById(String token, Long categoryId) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Category fetchedCategory = findCategoryById(categoryId);
        categoryRepository.delete(fetchedCategory);
        return fetchedCategory;
    }

    @Override
    public Page<Category> getAllCategories(String token, Integer pageNumber, Integer pageSize) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Pageable pagable = PageRequest.of(pageNumber, pageSize);
        return categoryRepository.findAll(pagable);
    }

    public List<Category> getCategoryByName(String name) {
        List<Category> categoryList = categoryRepository.findByName(name);
        Assert.noNullElements(categoryList, "Category with name "+name+" already exists");
        return categoryList;
    }

    public Category findCategoryById(Long categoryId) {
        Optional<Category> fetchedCategory = categoryRepository.findById(categoryId);
        Assert.notNull(fetchedCategory.get(), "Category not found");
        return fetchedCategory.get();
    }

    public List<Category> getCategoryListByName(String name) {
        List<Category> categoryList = categoryRepository.findByName(name);
        return categoryList;
    }
}
