package dev.sudu.productserviceoct3.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.Assert;

import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel {
    private String name;
//    @OneToMany(cascade = {CascadeType.PERSIST, CascadeType.REFRESH})
//    private List<Product> products;

    public Category() {}

    private Category(CategoryBuilder categoryBuilder) {
        Assert.hasText(categoryBuilder.name, "Category name cannot be empty");
        this.name = categoryBuilder.name;
    }

    public static CategoryBuilder builder() {
        return new CategoryBuilder();
    }

    public static class CategoryBuilder {
        private String name;

        public CategoryBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public Category build() {
            return new Category(this);
        }
    }
}
