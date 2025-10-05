package dev.sudu.productserviceoct3.services;

import dev.sudu.productserviceoct3.models.Category;
import org.springframework.data.domain.Page;

import javax.naming.AuthenticationException;

public interface CategoryService {
    Category createCategory(String token, String name) throws AuthenticationException;

    Category updateCategoryNameById(String token, Long categoryId, String name) throws AuthenticationException;

    Category getCategoryById(String token, Long categoryId) throws AuthenticationException;

    Category deleteCategoryById(String token, Long categoryId) throws AuthenticationException;

    Page<Category> getAllCategories(String token, Integer pageNumber, Integer pageSize) throws AuthenticationException;
}
