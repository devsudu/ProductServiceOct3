package dev.sudu.productserviceoct3.controllers;

import dev.sudu.productserviceoct3.dtos.ControllerResponseDto;
import dev.sudu.productserviceoct3.dtos.ProductImageResponseDto;
import dev.sudu.productserviceoct3.models.ProductImage;
import dev.sudu.productserviceoct3.services.ProductImageService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.naming.AuthenticationException;

@RestController
@RequestMapping("/productImage")
@AllArgsConstructor
public class ProductImageController {
    private ProductImageService productImageService;

    @GetMapping("/{imageId}/{token}")
    public ControllerResponseDto getImageById(@PathVariable("token") String token, @PathVariable("imageId") Long imageId) throws AuthenticationException {
        ProductImage productImage = productImageService.getImageById(token, imageId);
        return ControllerResponseDto.builder().setData(ProductImageResponseDto.from(productImage)).setCode(HttpStatus.OK).build();
    }

    @DeleteMapping("/{imageId}/{token}")
    public ControllerResponseDto deleteImageById(@PathVariable("token") String token, @PathVariable("imageId") Long imageId) throws AuthenticationException {
        ProductImage productImage = productImageService.deleteImageById(token, imageId);
        return ControllerResponseDto.builder().setData(ProductImageResponseDto.from(productImage)).setCode(HttpStatus.OK).build();
    }

    @GetMapping("/{token}/{pageNumber}/{pageSize}")
    public Page<ProductImage> getAllImages(@PathVariable("token") String token, @PathVariable("pageNumber") Integer pageNumber, @PathVariable("pageSize") Integer pageSize) throws AuthenticationException {
        return productImageService.getAllImages(token, pageNumber, pageSize);
    }
}
