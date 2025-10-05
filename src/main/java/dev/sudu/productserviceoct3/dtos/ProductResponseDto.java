package dev.sudu.productserviceoct3.dtos;

import dev.sudu.productserviceoct3.models.Category;
import dev.sudu.productserviceoct3.models.Product;
import dev.sudu.productserviceoct3.models.ProductImage;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private Double mrp;
    private Double sellingPrice;
    private List<ProductImage> images;
    private Category category;

    public static ProductResponseDto from(Product product) {
        if(product == null) return null;

        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(product.getId());
        productResponseDto.setName(product.getName());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setMrp(product.getMrp());
        productResponseDto.setSellingPrice(product.getSellingPrice());
        productResponseDto.setImages(product.getImages());
        productResponseDto.setCategory(product.getCategory());
        return productResponseDto;
    }

    public static List<ProductResponseDto> fromProducts(Page<Product> productsPage) {
        List<ProductResponseDto> productResponseDtos = new ArrayList<>();
        if(productsPage.getContent().isEmpty()) return productResponseDtos;

        productsPage.getContent().forEach(product -> productResponseDtos.add(from(product)));
        return productResponseDtos;
    }
}
