package com.fiasco.agsproducts.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id", nullable = false)
    private Long productId;

    @NotBlank(message = "Product name is required")
    @Column(name = "product_name", nullable = false)
    private String productName;

    @NotBlank(message = "Product description is required")
    @Column(name = "product_description", nullable = false)
    private String productDescription;

    @Min(0)
    @Column(name = "product_price", nullable = false)
    private BigDecimal productPrice;

    @Min(0)
    @Column(name = "product_stock", nullable = false)
    private Integer productStock;

    @Column(name = "create_date", updatable = false)
    @CreationTimestamp
    private Date create_date;

    @Column(name = "update_date")
    @UpdateTimestamp
    private Date last_update;

    public Product() {
    }

    public Product(Long productId, String productName, String productDescription, BigDecimal productPrice, Integer productStock, Date create_date, Date last_update) {
        this.productId = productId;
        this.productName = productName;
        this.productDescription = productDescription;
        this.productPrice = productPrice;
        this.productStock = productStock;
        this.create_date = create_date;
        this.last_update = last_update;
    }
}
