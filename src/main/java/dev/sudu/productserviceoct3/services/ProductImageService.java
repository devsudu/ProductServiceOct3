package dev.sudu.productserviceoct3.services;

import dev.sudu.productserviceoct3.models.ProductImage;
import org.springframework.data.domain.Page;

import javax.naming.AuthenticationException;

public interface ProductImageService {
    ProductImage createImage(String token, String image);

    ProductImage getImageById(String token, Long imageId) throws AuthenticationException;

    ProductImage updateImageById(String token, Long imageId, String image);

    ProductImage deleteImageById(String token, Long imageId) throws AuthenticationException;

    Page<ProductImage> getAllImages(String token, Integer pageNumber, Integer pageSize) throws AuthenticationException;
}
