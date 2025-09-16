package com.fiasco.agsproducts.controller;

import com.fiasco.agsproducts.entity.Accessory;
import com.fiasco.agsproducts.entity.GolfClub;
import com.fiasco.agsproducts.entity.Product;
import com.fiasco.agsproducts.service.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;
import java.util.Optional;

import static com.fiasco.agsproducts.helpers.ControllerHelper.updateIfNotNull;

@Validated
@RestController
@RequestMapping("api/products")
public class ProductController {
    private final ProductService productService;
    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        try {
            logger.info("GET: /api/products");

            List<Product> products = productService.findAllProducts();

            if (products.isEmpty()) {
                logger.warn("GET: /api/products - no products found");
                return ResponseEntity.noContent().build();
            }

            logger.info("GET: /api/products - Returning {} products.", products.size());
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            logger.error("GET: /api/products - Error fetching all products", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        try {
            Optional<Product> product = productService.findProductById(id);

            if (product.isPresent()) {
                logger.info("GET /api/products/{} - Product found", id);
                return ResponseEntity.ok(product.get());
            } else {
                logger.info("GET /api/products/{} - Product NOT found", id);
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            logger.error("GET /api/products/{} - Error fetching product", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/accessory/{id}")
    public ResponseEntity<Accessory> updateAccessory(@Valid @PathVariable Long id, @RequestBody Accessory updatedAccessory) {
        try {
            Optional<Product> existingProduct = productService.findProductById(id);

            if (existingProduct.isEmpty()) {
                logger.warn("PUT /api/products/accessory/{} - Product NOT found", id);
                return ResponseEntity.notFound().build();
            }

            Product product = existingProduct.get();

            if (!(product instanceof Accessory accessory)) {
                logger.warn("PUT /api/products/accessory/{} - Product is not an Accessory", id);
                return ResponseEntity.badRequest().build();
            }

            updateIfNotNull(updatedAccessory.getProductName(), accessory::setProductName);
            updateIfNotNull(updatedAccessory.getProductDescription(), accessory::setProductDescription);
            updateIfNotNull(updatedAccessory.getProductPrice(), accessory::setProductPrice);
            updateIfNotNull(updatedAccessory.getProductStock(), accessory::setProductStock);

            updateIfNotNull(updatedAccessory.getAccessoryType(), accessory::setAccessoryType);
            updateIfNotNull(updatedAccessory.getLast_update(), accessory::setLast_update);

            Accessory savedAccessory = (Accessory) productService.saveOrUpdateProduct(accessory);

            logger.info("PUT /api/products/accessory/{} - Accessory Product updated", id);
            return ResponseEntity.ok(savedAccessory);
        } catch (Exception e) {
            logger.error("PUT /api/products/accessory/{} - Error updating accessory product", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/golfclub/{id}")
    public ResponseEntity<GolfClub> updateGolfClub(@Valid @PathVariable Long id, @RequestBody GolfClub updatedGolfClub) {
        try {
            Optional<Product> existingProduct = productService.findProductById(id);

            if (existingProduct.isEmpty()) {
                logger.warn("PUT /api/products/golfclub/{} - Product NOT found", id);
                return ResponseEntity.notFound().build();
            }

            Product product = existingProduct.get();

            if (!(product instanceof GolfClub golfClub)) {
                logger.warn("PUt /api/products/golfclub/{} - Product is not a golf club", id);
                return ResponseEntity.badRequest().build();
            }

            updateIfNotNull(updatedGolfClub.getProductName(), golfClub::setProductName);
            updateIfNotNull(updatedGolfClub.getProductDescription(), golfClub::setProductDescription);
            updateIfNotNull(updatedGolfClub.getProductPrice(), golfClub::setProductPrice);
            updateIfNotNull(updatedGolfClub.getProductStock(), golfClub::setProductStock);

            updateIfNotNull(updatedGolfClub.getClubLength(), golfClub::setClubLength);
            updateIfNotNull(updatedGolfClub.getClubLoft(), golfClub::setClubLoft);
            updateIfNotNull(updatedGolfClub.getClubType(), golfClub::setClubType);
            updateIfNotNull(updatedGolfClub.getShaftType(), golfClub::setShaftType);
            updateIfNotNull(updatedGolfClub.getLast_update(), golfClub::setLast_update);

            GolfClub savedGolfClub = (GolfClub) productService.saveOrUpdateProduct(golfClub);
            logger.info("PUT /api/products/golfclub/{} - Golf Club Product Updated", id);
            return ResponseEntity.ok(savedGolfClub);
        } catch (Exception e) {
            logger.error("PUT /api/products/golfclub/{} - Error updating golf club product", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@Valid @PathVariable Long id) {
        try {
            Optional<Product> product = productService.findProductById(id);

            if (product.isPresent()) {
                logger.info("DELETE /api/products/{} - Product found", id);
                productService.deleteProductById(id);

                logger.info("DELETE /api/products/{}} - Product deleted", id);
                return ResponseEntity.ok("Product deleted successfully");
            } else {
                logger.warn("DELETE /api/products/{} - Product NOT found", id);
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            logger.error("DELETE /api/products/{} - Error deleting product", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while deleting the product");
        }
    }

    @PostMapping("/golfclub")
    public ResponseEntity<Object> createGolfClub(@Valid @RequestBody GolfClub golfClub) {
        try {
            Product saved = productService.saveOrUpdateProduct(golfClub);
            logger.info("POST /api/products/golfclub - Golfclub product created: {}", saved.getProductName());
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            logger.error("POST /api/products/golfclub - Error creating product", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while creating the product");
        }
    }

    @PostMapping("/accessory")
    public ResponseEntity<Object> createAccessory(@Valid @RequestBody Accessory accessory) {
        try {
            Product saved = productService.saveOrUpdateProduct(accessory);
            logger.info("POST /api/products/accessory - Accessory product created: {}", saved.getProductName());
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            logger.error("POST /api/products/accessory - Error creating product: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while creating the product");
        }
    }

    @GetMapping("report-generator")
    public ResponseEntity<byte[]> downloadCsv() throws IOException {
        List<Product> products = productService.findAllProducts();

        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

            Writer writer = getWriter(byteArrayOutputStream, products);
            writer.flush();

            byte[] csvContent = byteArrayOutputStream.toByteArray();

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=products.csv")
                    .contentType(MediaType.parseMediaType("text/csv"))
                    .body(csvContent);

        } catch (Exception e) {
            logger.error("GET /api/products/report-generator - Error generating report", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    private static Writer getWriter(ByteArrayOutputStream byteArrayOutputStream, List<Product> products) throws IOException {
        Writer writer = new OutputStreamWriter(byteArrayOutputStream);

        writer.write("ProductId,ProductName,ProductDescription,ProductPrice,ProductStock,Type,ClubType,ShaftType,ClubLength,ClubLoft,CreateDate,UpdateDate\n");

        for (Product product : products) {
            if (product instanceof Accessory accessory) {
                writer.write(writeForAccessory(accessory, product) + "," +
                        product.getCreate_date() + "," +
                        product.getLast_update() + "\n");
            } else if (product instanceof GolfClub golfClub) {
                writer.write(writeForGolfClub(golfClub, product) + "," +
                        product.getCreate_date() + "," +
                        product.getLast_update() + "\n");
            }
        }
        return writer;
    }

    private static String writeForAccessory(Accessory accessory, Product product) {
        return writeForProductBasics(product) + "," +
                accessory.getAccessoryType() + ",N/A,N/A,N/A,N/A";
    }

    private static String writeForGolfClub(GolfClub golfClub, Product product) {
        return writeForProductBasics(product) + "," +
                "GOLF CLUB," +
                golfClub.getClubType() + "," +
                golfClub.getShaftType() + "," +
                golfClub.getClubLength() + "," +
                golfClub.getClubLoft();
    }

    private static String writeForProductBasics(Product product) {
        return product.getProductId() + "," +
                product.getProductName() + "," +
                product.getProductDescription() + "," +
                product.getProductPrice() + "," +
                product.getProductStock();
    }
}
