package dev.sudu.productserviceoct3.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.Assert;

@Getter
@Setter
@Entity
public class ProductImage extends BaseModel {
    private String image;
    private Boolean isPrimary;
    private Boolean isActive;

    public ProductImage() {}

    private ProductImage(ProductImageBuilder productImageBuilder) {
        Assert.hasText(productImageBuilder.image, "Image must not be null or empty");
        this.image = productImageBuilder.image;
        this.isPrimary = productImageBuilder.isPrimary;
        this.isActive = true;
    }

    public static ProductImageBuilder builder() {
        return new ProductImageBuilder();
    }

    public static class ProductImageBuilder {
        private String image;
        private Boolean isPrimary;
        private Boolean isActive;

        public ProductImageBuilder image(String image) {
            this.image = image;
            return this;
        }

        public ProductImageBuilder isPrimary(Boolean primary) {
            isPrimary = primary;
            return this;
        }

        public ProductImageBuilder isActive(Boolean active) {
            isActive = active;
            return this;
        }

        public ProductImage build() {
            return new ProductImage(this);
        }
    }
}
