package dev.sudu.productserviceoct3.controllers;

import dev.sudu.productserviceoct3.dtos.ApiResponse;
import dev.sudu.productserviceoct3.dtos.CategoryResponseDto;
import dev.sudu.productserviceoct3.models.Category;
import dev.sudu.productserviceoct3.services.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.naming.AuthenticationException;

@RestController
@RequestMapping("/categories")
@AllArgsConstructor
public class CategoryController {
    private CategoryService categoryService;

    @PostMapping("/{name}/{token}")
    public ApiResponse<CategoryResponseDto> createCategory(@PathVariable("token") String token, @PathVariable("name") String name) throws AuthenticationException {
        Category category = categoryService.createCategory(token, name);
        return new ApiResponse<>("Category Created", HttpStatus.OK, CategoryResponseDto.from(category));
//        return ControllerResponseDto.builder().setData(CategoryResponseDto.from(category)).setCode(HttpStatus.CREATED).build();
    }

    @PatchMapping("/{categoryId}/{name}/{token}")
    public ApiResponse<CategoryResponseDto> updateCategoryNameById(@PathVariable("token") String token, @PathVariable("categoryId") Long categoryId, @PathVariable("name") String name) throws AuthenticationException {
        Category category = categoryService.updateCategoryNameById(token, categoryId, name);
        return new ApiResponse<>("Category Updated", HttpStatus.ACCEPTED, CategoryResponseDto.from(category));
//        return ControllerResponseDto.builder().setData(CategoryResponseDto.from(category)).setCode(HttpStatus.OK).build();
    }

    @GetMapping("/{categoryId}/{token}")
    public ApiResponse<CategoryResponseDto> getCategoryById(@PathVariable("token") String token, @PathVariable("categoryId") Long categoryId) throws AuthenticationException {
        Category category = categoryService.getCategoryById(token, categoryId);
        return new ApiResponse<>("Success", HttpStatus.OK, CategoryResponseDto.from(category));
        //        return ControllerResponseDto.builder().setData(CategoryResponseDto.from(category)).setCode(HttpStatus.OK).build();
    }

    @DeleteMapping("/{categoryId}/{token}")
    public ApiResponse<CategoryResponseDto> deleteCategoryById(@PathVariable("token") String token, @PathVariable("categoryId") Long categoryId) throws AuthenticationException {
        Category category = categoryService.deleteCategoryById(token, categoryId);
        return new ApiResponse<>("Deleted", HttpStatus.ACCEPTED, CategoryResponseDto.from(category));
        //        return ControllerResponseDto.builder().setData(CategoryResponseDto.from(category)).setCode(HttpStatus.OK).build();
    }

    @GetMapping("/pageNumber/{pageNumber}/pageSize/{pageSize}/{token}")
    public ApiResponse<Page<Category>> getAllCategories(@PathVariable("token") String token, @PathVariable("pageNumber") Integer pageNumber, @PathVariable("pageSize") Integer pageSize) throws AuthenticationException {
        Page<Category> categories = categoryService.getAllCategories(token, pageNumber, pageSize);
        return new ApiResponse<>("Success", HttpStatus.OK, categories);
    }
}
