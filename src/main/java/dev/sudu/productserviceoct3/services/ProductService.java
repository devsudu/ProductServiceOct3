package dev.sudu.productserviceoct3.services;

import dev.sudu.productserviceoct3.models.Category;
import dev.sudu.productserviceoct3.models.Product;
import org.springframework.data.domain.Page;

import javax.naming.AuthenticationException;
import java.util.List;

public interface ProductService {
    Product createProduct(String token, String name, String description, Double mrp, Double sellingPrice, List<String> images, Category category) throws AuthenticationException;

    Product getProductById(String token, Long productId) throws AuthenticationException;

    // update all variables
    Product updateProductById(String token, Long productId, String name, String description, Double mrp, Double sellingPrice, List<String> images, String category) throws AuthenticationException;

    Product updateProductNameById(String token, Long productId, String productName) throws AuthenticationException;

    Product updateProductDescriptionById(String token, Long productId, String productDescription) throws AuthenticationException;

    Product updateProductMrpById(String token, Long productId, Double mrp) throws AuthenticationException;

    Product updateProductSellingPriceById(String token, Long productId, Double sellingPrice) throws AuthenticationException;

    Product updateProductMrpAndSellingPriceById(String token, Long productId, Double mrp, Double sellingPrice) throws AuthenticationException;

    Product updateProductCategoryByProductId(String token, Long productId, Long categoryId) throws AuthenticationException;

    Product updateAllImageOfProductById(String token, Long productId, List<String> images) throws AuthenticationException;

    Product updateSingleProductImageByProductIdAndImageId(String token, Long productId, Long imageId, String image) throws AuthenticationException;

    Product removeProductImageByProductIdAndImageId(String token, Long productId, Long imageId) throws AuthenticationException;

    Page<Product> getAllProducts(String token, Long categoryId, Integer pageNumber, Integer pageSize) throws AuthenticationException;

    Product removeProductById(String token, Long productId) throws AuthenticationException;

}
