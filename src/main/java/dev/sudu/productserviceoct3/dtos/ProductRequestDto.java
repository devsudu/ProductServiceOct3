package dev.sudu.productserviceoct3.dtos;

import dev.sudu.productserviceoct3.models.Category;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductRequestDto {
    private Long id;
    private String name;
    private String description;
    private Double mrp;
    private Double sellingPrice;
    private List<String> images;
    private Category category;
}
