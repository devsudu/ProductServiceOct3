package dev.sudu.productserviceoct3.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.springframework.util.Assert;

import java.util.List;

@Getter
@Setter
@Entity
public class Product extends BaseModel {
    private String name;
    private String description;
    private Double mrp;
    private Double sellingPrice;
    // Product  ProductImage  ==> 1:M
    //    1        M
    //    1        1
    @ManyToMany(fetch = FetchType.EAGER)
//    @NotFound(action = NotFoundAction.IGNORE)//Look at this!
    private List<ProductImage> images;
    // Product  Category  ==> M:1
    //    1        1
    //    M        1
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL) // Or EAGER, but LAZY is generally preferred
    private Category category;

    public Product() {}

    private Product(ProductBuilder productBuilder) {
        Assert.hasText(productBuilder.name, "product name must not be null or empty");
        Assert.hasText(productBuilder.description, "product description must not be null or empty");
        Assert.notNull(productBuilder.mrp, "product mrp must not be null");
//        Assert.notEmpty(productBuilder.images, "product images must not be null or empty");
        Assert.notNull(productBuilder.category, "product category must not be null");

        if(productBuilder.sellingPrice > productBuilder.mrp){
            throw new IllegalArgumentException("sellingPrice must be less than or equal to productBuilder.mrp");
        }

        super.setId(productBuilder.id);
        this.name = productBuilder.name;
        this.description = productBuilder.description;
        this.mrp = productBuilder.mrp;
        this.sellingPrice = productBuilder.sellingPrice;
        this.images = productBuilder.images;
        this.category = productBuilder.category;
    }

    public static ProductBuilder builder() {
        return new ProductBuilder();
    }

    public static class ProductBuilder {
        private Long id;
        private String name;
        private String description;
        private Double mrp;
        private Double sellingPrice;
        private List<ProductImage> images;
        private Category category;

        public ProductBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public ProductBuilder name(String name) {
            this.name = name;
            return this;
        }

        public ProductBuilder description(String description) {
            this.description = description;
            return this;
        }

        public ProductBuilder mrp(Double mrp) {
            this.mrp = mrp;
            return this;
        }

        public ProductBuilder sellingPrice(Double sellingPrice) {
            this.sellingPrice = sellingPrice;
            return this;
        }

        public ProductBuilder images(List<ProductImage> images) {
            this.images = images;
            return this;
        }

        public ProductBuilder category(Category category) {
            this.category = category;
            return this;
        }

        public Product build() {
            return new Product(this);
        }
    }
}
