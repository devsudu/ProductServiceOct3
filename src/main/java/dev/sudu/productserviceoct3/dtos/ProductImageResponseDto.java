package dev.sudu.productserviceoct3.dtos;

import dev.sudu.productserviceoct3.models.ProductImage;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductImageResponseDto {
    private Long id;
    private String image;

    public static ProductImageResponseDto from(ProductImage productImage) {
        if(productImage == null) return null;

        ProductImageResponseDto productImageResponseDto = new ProductImageResponseDto();
        productImageResponseDto.setId(productImage.getId());
        productImageResponseDto.setImage(productImage.getImage());
        return productImageResponseDto;
    }
}
