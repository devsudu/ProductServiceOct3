package dev.sudu.productserviceoct3.controllers;

import dev.sudu.productserviceoct3.commons.AuthCommons;
import dev.sudu.productserviceoct3.dtos.*;
import dev.sudu.productserviceoct3.models.Product;
import dev.sudu.productserviceoct3.services.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.naming.AuthenticationException;
import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {
    private ProductService productService;

    @PostMapping("/{token}")
    public ApiResponse<ProductResponseDto> createProduct(@RequestBody ProductRequestDto productRequestDto, @PathVariable("token") String token) throws AuthenticationException {
        Product product = productService.createProduct(token, productRequestDto.getName(), productRequestDto.getDescription(), productRequestDto.getMrp(), productRequestDto.getSellingPrice(), productRequestDto.getImages(), productRequestDto.getCategory());
        return new ApiResponse<>("Product created", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.CREATED).build();
    }

    @GetMapping("/{productId}/{token}")
    public ApiResponse<ProductResponseDto> getProductById(@PathVariable("token") String token, @PathVariable("productId") Long productId) throws AuthenticationException {
        Product product = productService.getProductById(token, productId);
        return new ApiResponse<>("Success", HttpStatus.OK, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.OK).build();
    }

    @PatchMapping("/{token}")
    public ApiResponse<ProductResponseDto> updateProductById(@RequestBody ProductRequestDto productRequestDto, @PathVariable("token") String token) throws AuthenticationException {
        Product product = productService.updateProductById(token, productRequestDto.getId(), productRequestDto.getName(), productRequestDto.getDescription(), productRequestDto.getMrp(), productRequestDto.getSellingPrice(), productRequestDto.getImages(), productRequestDto.getCategory().getName());
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.CREATED).build();
    }

    @PatchMapping("/name/{productId}/{productName}/{token}")
    public ApiResponse<ProductResponseDto> updateProductNameById(@PathVariable("token") String token, @PathVariable("productId") Long productId, @PathVariable("productName") String productName) throws AuthenticationException {
        Product product = productService.updateProductNameById(token, productId, productName);
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.ACCEPTED).build();
    }

    @PatchMapping("/description/{productId}/{description}/{token}")
    public ApiResponse<ProductResponseDto> updateProductDescriptionById(@PathVariable("token") String token, @PathVariable("productId") Long productId, @PathVariable("description") String description) throws AuthenticationException {
        Product product = productService.updateProductDescriptionById(token, productId, description);
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.ACCEPTED).build();
    }

    @PatchMapping("/mrp/{productId}/{mrp}/{token}")
    public ApiResponse<ProductResponseDto> updateProductMrpById(@PathVariable("token") String token, @PathVariable("productId") Long productId, @PathVariable("mrp") Double mrp) throws AuthenticationException {
        Product product = productService.updateProductMrpById(token, productId, mrp);
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.ACCEPTED).build();
    }

    @PatchMapping("/sellingPrice/{productId}/{sellingPrice}/{token}")
    public ApiResponse<ProductResponseDto> updateProductSellingPriceById(@PathVariable("token") String token, @PathVariable("productId") Long productId, @PathVariable("sellingPrice") Double sellingPrice) throws AuthenticationException {
        Product product = productService.updateProductSellingPriceById(token, productId, sellingPrice);
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.ACCEPTED).build();
    }

    @PatchMapping("/{productId}/mrp/{mrp}/sellingPrice/{sellingPrice}/{token}")
    public ApiResponse<ProductResponseDto> updateProductMrpAndSellingPriceById(@PathVariable("token") String token, @PathVariable("productId") Long productId, @PathVariable("mrp")  Double mrp, @PathVariable("sellingPrice") Double sellingPrice) throws AuthenticationException {
        Product product = productService.updateProductMrpAndSellingPriceById(token, productId, mrp, sellingPrice);
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.ACCEPTED).build();
    }

    @PatchMapping("/{productId}/category/{categoryId}/{token}")
    public ApiResponse<ProductResponseDto> updateProductCategoryByProductId(@PathVariable("token") String token, @PathVariable("productId") Long productId, @PathVariable("categoryId") Long categoryId) throws AuthenticationException {
        Product product = productService.updateProductCategoryByProductId(token, productId, categoryId);
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.ACCEPTED).build();
    }

    @PatchMapping("/{productId}/images/{token}")
    public ApiResponse<ProductResponseDto> updateAllImageOfProductById(@PathVariable("token") String token, @PathVariable("productId") Long productId, @RequestBody List<String> images) throws AuthenticationException {
        Product product = productService.updateAllImageOfProductById(token, productId, images);
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.ACCEPTED).build();
    }

    @PatchMapping("/{productId}/image/{imageId}/{token}")
    public ApiResponse<ProductResponseDto> removeProductImageByProductIdAndImageId(@PathVariable("token") String token, @PathVariable("productId") Long productId, @PathVariable("imageId") Long imageId) throws AuthenticationException {
        Product product = productService.removeProductImageByProductIdAndImageId(token, productId, imageId);
        return new ApiResponse<>("Updated", HttpStatus.ACCEPTED, ProductResponseDto.from(product));
//        return ControllerResponseDto.builder().setData(ProductResponseDto.from(product)).setCode(HttpStatus.ACCEPTED).build();
    }

    @GetMapping("/{categoryId}/{pageNumber}/{pageSize}/{token}")
    public ApiResponse<List<ProductResponseDto>> getAllProducts(@PathVariable("token") String token, @PathVariable("categoryId") Long categoryId, @PathVariable("pageNumber") Integer pageNumber, @PathVariable("pageSize") Integer pageSize) throws AuthenticationException {
        Page<Product> pageOfProducts = productService.getAllProducts(token, categoryId, pageNumber, pageSize);
        return new ApiResponse<List<ProductResponseDto>>("Success", HttpStatus.OK, ProductResponseDto.fromProducts(pageOfProducts));
    }

    @DeleteMapping("/{productId}/{token}")
    public ApiResponse<ProductResponseDto> removeProduct(@PathVariable("token") String token, @PathVariable("productId") Long productId) throws AuthenticationException {
        Product product = productService.removeProductById(token, productId);
        return new ApiResponse<>("Deleted", HttpStatus.OK, ProductResponseDto.from(product));
    }
}
