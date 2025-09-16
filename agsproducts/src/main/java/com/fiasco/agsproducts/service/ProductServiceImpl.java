package com.fiasco.agsproducts.service;

import com.fiasco.agsproducts.dao.AccessoryRepository;
import com.fiasco.agsproducts.dao.GolfClubRepository;
import com.fiasco.agsproducts.dao.ProductRepository;
import com.fiasco.agsproducts.entity.Accessory;
import com.fiasco.agsproducts.entity.GolfClub;
import com.fiasco.agsproducts.entity.Product;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    private static final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);
    private final ProductRepository productRepository;
    private final GolfClubRepository golfClubRepository;
    private final AccessoryRepository accessoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, GolfClubRepository golfClubRepository, AccessoryRepository accessoryRepository) {
        this.productRepository = productRepository;
        this.golfClubRepository = golfClubRepository;
        this.accessoryRepository = accessoryRepository;
    }

    @Override
    public Product saveOrUpdateProduct(Product product) {
        logger.info("Saving or updating product: {}", product);
        if (product instanceof GolfClub) {
            logger.info("Saving or updating product - GOLF CLUB: {}", product);
            return golfClubRepository.save((GolfClub) product);
        } else if (product instanceof Accessory) {
            logger.info("Saving or updating product - ACCESSORY: {}", product);
            return accessoryRepository.save((Accessory) product);
        } else {
            return productRepository.save(product);
        }
    }

    public void deleteProductById(Long productId) {
        if (productRepository.existsById(productId)) {
            logger.info("Deleting Product: {}", productId);
            productRepository.deleteById(productId);
        } else {
            logger.warn("Attempted to delete product with ID: {} but it was not found", productId);
        }
    }

    public List<Product> findAllProducts() {
        logger.info("Fetching all products");
        return productRepository.findAll();
    }

    public Optional<Product> findProductById(Long id) {
        logger.info("Fetching product with ID: {}", id);
        return productRepository.findById(id);
    }

}


