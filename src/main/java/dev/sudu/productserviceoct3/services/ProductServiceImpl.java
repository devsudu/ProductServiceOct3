package dev.sudu.productserviceoct3.services;

import dev.sudu.productserviceoct3.commons.AuthCommons;
import dev.sudu.productserviceoct3.models.Category;
import dev.sudu.productserviceoct3.models.Product;
import dev.sudu.productserviceoct3.models.ProductImage;
import dev.sudu.productserviceoct3.repositories.CategoryRepository;
import dev.sudu.productserviceoct3.repositories.ProductImageRepository;
import dev.sudu.productserviceoct3.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.naming.AuthenticationException;
import java.util.*;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;
    private ProductImageRepository productImageRepository;
    private AuthCommons authCommons;

    @Override
    public Product createProduct(String token, String name, String description, Double mrp, Double sellingPrice, List<String> images, Category category) throws AuthenticationException {
        //TODO: check user is logged in and authenticated
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        List<Product> productList = getProductByName(name);
        Category fetchedCategory = getCategoryByName(category.getName());
        if(fetchedCategory == null) {
            fetchedCategory = category;
        }

//        List<ProductImage> productImages = images.stream().map(image -> ProductImage.builder().image(image).isActive(true).isPrimary(false).build()).toList();
//        productImages.get(0).setIsPrimary(true);

        return productRepository.save(Product.builder().name(name).description(description).mrp(mrp).sellingPrice(sellingPrice).images(new ArrayList<>()).category(fetchedCategory).build());
    }

    @Override
    public Product getProductById(String token, Long productId) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        return getProductById(productId);
    }

    @Override
    public Product updateProductById(String token, Long productId, String name, String description, Double mrp, Double sellingPrice, List<String> images, String category) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        fetchedProduct.setName(name);
        fetchedProduct.setDescription(description);
        fetchedProduct.setMrp(mrp);
        fetchedProduct.setSellingPrice(sellingPrice);
        Category fetchedCategory = getCategoryByName(category);
        if(fetchedCategory == null) {
            fetchedProduct.setCategory(Category.builder().setName(category).build());
        }else{
            fetchedProduct.setCategory(fetchedCategory);
        }
        return productRepository.save(fetchedProduct);
    }

    @Override
    public Product updateProductNameById(String token, Long productId, String productName) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        fetchedProduct.setName(productName);
        return productRepository.save(fetchedProduct);
//        return productRepository.save(Product.builder().name(productName).description(fetchedProduct.getDescription()).mrp(fetchedProduct.getMrp()).sellingPrice(fetchedProduct.getSellingPrice()).images(fetchedProduct.getImages()).category(fetchedProduct.getCategory()).build());
    }

    @Override
    public Product updateProductDescriptionById(String token, Long productId, String productDescription) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        fetchedProduct.setDescription(productDescription);
        return productRepository.save(fetchedProduct);
//        return productRepository.save(Product.builder().name(fetchedProduct.getName()).description(productDescription).mrp(fetchedProduct.getMrp()).sellingPrice(fetchedProduct.getSellingPrice()).images(fetchedProduct.getImages()).category(fetchedProduct.getCategory()).build());
    }

    @Override
    public Product updateProductMrpById(String token, Long productId, Double mrp) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        if(mrp < fetchedProduct.getSellingPrice()) {
            throw new IllegalArgumentException("Mrp shoul be greater than selling price");
        }
        fetchedProduct.setMrp(mrp);

        return productRepository.save(fetchedProduct);
//        return productRepository.save(Product.builder().name(fetchedProduct.getName()).description(fetchedProduct.getDescription()).mrp(mrp).sellingPrice(fetchedProduct.getSellingPrice()).images(fetchedProduct.getImages()).category(fetchedProduct.getCategory()).build());
    }

    @Override
    public Product updateProductSellingPriceById(String token, Long productId, Double sellingPrice) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        if(fetchedProduct.getMrp() < sellingPrice) {
            throw new IllegalArgumentException("Selling price should be smaller than mrp price");
        }
        fetchedProduct.setSellingPrice(sellingPrice);

        return productRepository.save(fetchedProduct);
//        return productRepository.save(Product.builder().name(fetchedProduct.getName()).description(fetchedProduct.getDescription()).mrp(fetchedProduct.getMrp()).sellingPrice(sellingPrice).images(fetchedProduct.getImages()).category(fetchedProduct.getCategory()).build());
    }

    @Override
    public Product updateProductMrpAndSellingPriceById(String token, Long productId, Double mrp, Double sellingPrice) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        if(mrp < sellingPrice) {
            throw new IllegalArgumentException("Selling price should be smaller than mrp price");
        }
        fetchedProduct.setSellingPrice(sellingPrice);
        fetchedProduct.setMrp(mrp);

        return productRepository.save(fetchedProduct);
//        return productRepository.save(Product.builder().name(fetchedProduct.getName()).description(fetchedProduct.getDescription()).mrp(mrp).sellingPrice(sellingPrice).images(fetchedProduct.getImages()).category(fetchedProduct.getCategory()).build());
    }

    @Override
    public Product updateProductCategoryByProductId(String token, Long productId, Long categoryId) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        Category category = getProductCategoryById(categoryId);
        fetchedProduct.setCategory(category);

        return productRepository.save(fetchedProduct);
    }

    @Override
    public Product updateAllImageOfProductById(String token, Long productId, List<String> images) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);

        List<ProductImage> existingProductImages = getProductImagesByImages(images);
        Map<String, ProductImage> productMap = new HashMap<>();

        existingProductImages.stream().forEach(productImage -> productMap.put(productImage.getImage(), productImage));

        for(String image : images) {
            if(!productMap.containsKey(image)) {
                productMap.put(image, ProductImage.builder().image(image).isActive(true).isPrimary(false).build());
            }
        }

        List<ProductImage> mergedNewProductImages = productMap.values().stream().collect(Collectors.toList());
        fetchedProduct.setImages(mergedNewProductImages);
        return productRepository.save(fetchedProduct);
//        return productRepository.save(Product.builder().name(fetchedProduct.getName()).description(fetchedProduct.getDescription()).mrp(fetchedProduct.getMrp()).sellingPrice(fetchedProduct.getSellingPrice()).images(mergedNewProductImages).category(fetchedProduct.getCategory()).build());
    }

    @Override
    public Product updateSingleProductImageByProductIdAndImageId(String token, Long productId, Long imageId, String newImage) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        List<ProductImage> productImageList = fetchedProduct.getImages();
        List<ProductImage> filteredProductImageList = productImageList.stream().filter(productImage -> !productImage.getId().equals(imageId)).toList();
        filteredProductImageList.add(ProductImage.builder().image(newImage).isActive(true).isPrimary(false).build());
        filteredProductImageList.get(0).setIsPrimary(true);
        fetchedProduct.setImages(filteredProductImageList);

        return productRepository.save(fetchedProduct);
    }

    @Override
    public Product removeProductImageByProductIdAndImageId(String token, Long productId, Long imageId) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        List<ProductImage> productImageList = fetchedProduct.getImages();
        List<ProductImage> filteredProductImageList = productImageList.stream().filter(productImage -> !productImage.getId().equals(imageId)).toList();
        filteredProductImageList.get(0).setIsPrimary(true);
        fetchedProduct.setImages(filteredProductImageList);

        return productRepository.save(fetchedProduct);
    }

    @Override
    public Page<Product> getAllProducts(String token, Long categoryId, Integer pageNumber, Integer pageSize) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        if(pageNumber < 0 || pageSize < 1) {
            throw new IllegalArgumentException("pageNumber and pageSize must be greater than 0");
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return productRepository.findAllByCategory_Id(categoryId, pageable);
    }

    @Override
    public Product removeProductById(String token, Long productId) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Product fetchedProduct = getProductById(productId);
        Assert.notNull(fetchedProduct, "Product not found");
        productRepository.deleteById(productId);
        return fetchedProduct;
    }

    public List<Product> getProductByName(String name) {
        List<Product> productList = productRepository.findByName(name);
        if(!productList.isEmpty()){
            throw new RuntimeException("Product with name "+name+" already exists");
        }
        return productList;
    }

    public Product getProductById(Long productId) {
        Optional<Product> fetchedProduct = productRepository.findById(productId);
        if(fetchedProduct.isEmpty()) {
            throw new RuntimeException("Product with id "+productId+" not found");
        }
        return fetchedProduct.get();
    }

    public Category getProductCategoryById(Long productCategoryId) {
        Optional<Category> fetchedCategory = categoryRepository.findById(productCategoryId);
        Assert.notNull(fetchedCategory.get(), "Category not found");
        return fetchedCategory.get();
    }

    public Category getCategoryByName(String name) {
        List<Category> fetchedCategories = categoryRepository.findByName(name);
        if(fetchedCategories.isEmpty()) {
            return null;
        }
        System.out.println(fetchedCategories.get(0).getName());
        return fetchedCategories.get(0);
    }

    public ProductImage getProductImageById(Long productImageId) {
        Optional<ProductImage> fetchedProductImage = productImageRepository.findById(productImageId);
        Assert.notNull(fetchedProductImage.get(), "Product image not found");
        return fetchedProductImage.get();
    }

    public List<ProductImage> getProductImagesByProductIds(List<Long> productIds) {
        return productImageRepository.findAllById(productIds);
    }

    public List<ProductImage> getProductImagesByImages(List<String> images) {
        List<ProductImage> productImages = new ArrayList<>();
        for(String image : images) {
            productImageRepository.findAllByImage(image).stream().forEach(productImage -> productImages.add(productImage));
        }
        return productImages;
    }

}
