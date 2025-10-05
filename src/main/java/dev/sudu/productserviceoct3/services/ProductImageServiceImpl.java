package dev.sudu.productserviceoct3.services;

import dev.sudu.productserviceoct3.commons.AuthCommons;
import dev.sudu.productserviceoct3.models.ProductImage;
import dev.sudu.productserviceoct3.repositories.ProductImageRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductImageServiceImpl implements ProductImageService {
    private ProductImageRepository productImageRepository;
    private AuthCommons authCommons;

    @Override
    public ProductImage createImage(String token, String image) {
        return null;
    }

    @Override
    public ProductImage getImageById(String token, Long imageId) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }
        return productImageRepository.findById(imageId).orElse(null);
    }

    @Override
    public ProductImage updateImageById(String token, Long imageId, String image) {
        return null;
    }

    @Override
    public ProductImage deleteImageById(String token, Long imageId) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Optional<ProductImage> optionalImage = productImageRepository.findById(imageId);
        productImageRepository.deleteById(imageId);
        return optionalImage.orElse(null);
    }

    @Override
    public Page<ProductImage> getAllImages(String token, Integer pageNumber, Integer pageSize) throws AuthenticationException {
        if(!authCommons.validateToken(token)) {
            throw new AuthenticationException("Invalid token");
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return productImageRepository.findAll(pageable);
    }
}
