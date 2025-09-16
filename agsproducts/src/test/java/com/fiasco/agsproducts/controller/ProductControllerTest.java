package com.fiasco.agsproducts.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fiasco.agsproducts.entity.*;
import com.fiasco.agsproducts.service.ProductService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
@WithMockUser
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    LocalDate localCreateDate = LocalDate.now().minusDays(2);
    LocalDate localUpdateDate = LocalDate.now();

    Date createDate = Date.from(localCreateDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    Date updateDate = Date.from(localUpdateDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

    private Accessory getSampleAccessory() {
        Accessory accessory = new Accessory();
        accessory.setProductId(1L);
        accessory.setProductName("Test Accessory");
        accessory.setProductDescription("Test Desc");
        accessory.setProductPrice(BigDecimal.valueOf(99.99));
        accessory.setProductStock(10);
        accessory.setAccessoryType(AccessoryType.APPAREL);
        accessory.setCreate_date(createDate);
        accessory.setLast_update(updateDate);
        return accessory;
    }

    private GolfClub getSampleGolfClub() {
        GolfClub club = new GolfClub();
        club.setProductId(2L);
        club.setProductName("Test GolfClub");
        club.setProductDescription("GolfClub Desc");
        club.setProductPrice(BigDecimal.valueOf(199.99));
        club.setProductStock(5);
        club.setClubType(ClubType.DRIVER);
        club.setShaftType(ShaftType.STIFF);
        club.setClubLength(45.5);
        club.setClubLoft(10.5);
        club.setCreate_date(createDate);
        club.setLast_update(updateDate);
        return club;
    }

    @Test
    public void testGetAllProducts() throws Exception {
        List<Product> products = List.of(getSampleAccessory(), getSampleGolfClub());
        when(productService.findAllProducts()).thenReturn(products);

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    public void testGetProductById() throws Exception {
        Product sampleProduct = getSampleAccessory();
        when(productService.findProductById(sampleProduct.getProductId())).thenReturn(Optional.of(sampleProduct));

        mockMvc.perform(get("/api/products/" + sampleProduct.getProductId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accessoryType").value("APPAREL"));
    }

    @Test
    public void testUpdateAccessory() throws Exception {
        Accessory existingAccessory = getSampleAccessory();
        Accessory updatedAccessory = getSampleAccessory();

        updatedAccessory.setProductName("Test Accessory 2");
        updatedAccessory.setAccessoryType(AccessoryType.GLOVES);

        when(productService.findProductById(existingAccessory.getProductId())).thenReturn(Optional.of(existingAccessory));
        when(productService.saveOrUpdateProduct(any())).thenReturn(updatedAccessory);

        mockMvc.perform(put("/api/products/accessory/" + existingAccessory.getProductId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedAccessory))
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productName").value("Test Accessory 2"))
                .andExpect(jsonPath("$.accessoryType").value("GLOVES"));

    }

    @Test
    public void testUpdateGolfClub() throws Exception {
        GolfClub existingGolfClub = getSampleGolfClub();
        GolfClub updatedGolfClub = getSampleGolfClub();

        updatedGolfClub.setProductName("Test GolfClub 2");
        updatedGolfClub.setClubLoft(62.00);

        when(productService.findProductById(existingGolfClub.getProductId())).thenReturn(Optional.of(existingGolfClub));
        when(productService.saveOrUpdateProduct(any())).thenReturn(updatedGolfClub);

        mockMvc.perform(put("/api/products/golfclub/" + existingGolfClub.getProductId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedGolfClub))
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productName").value("Test GolfClub 2"))
                .andExpect(jsonPath("$.clubLoft").value(62.00));

    }

    @Test
    public void testDeleteProduct() throws Exception {
        Product sampleProduct = getSampleAccessory();
        Long productId = sampleProduct.getProductId();

        when(productService.findProductById(productId))
                .thenReturn(Optional.of(sampleProduct));

        mockMvc.perform(delete("/api/products/" + productId)
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Product deleted successfully"));

        verify(productService, times(1)).deleteProductById(productId);
    }

    @Test
    public void testCreateGolfClub() throws Exception {
        GolfClub newClub = getSampleGolfClub();
        when(productService.saveOrUpdateProduct(any(GolfClub.class))).thenReturn(newClub);

        mockMvc.perform(post("/api/products/golfclub")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newClub))
                        .with(csrf()))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.productName").value("Test GolfClub"))
                .andExpect(jsonPath("$.clubType").value("DRIVER"))
                .andExpect(jsonPath("$.shaftType").value("STIFF"))
                .andExpect(jsonPath("$.clubLength").value(45.5))
                .andExpect(jsonPath("$.clubLoft").value(10.5));
    }

    @Test
    public void testCreateAccessory() throws Exception {
        Accessory newAccessory = getSampleAccessory();
        when(productService.saveOrUpdateProduct(any(Accessory.class))).thenReturn(newAccessory);

        mockMvc.perform(post("/api/products/accessory")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newAccessory))
                        .with(csrf()))
                .andExpect(jsonPath("$.productName").value("Test Accessory"))
                .andExpect(jsonPath("$.accessoryType").value("APPAREL"));
    }

    @Test
    public void testGenerateReport() throws Exception {
        List<Product> sampleProducts = List.of(getSampleAccessory(), getSampleGolfClub());
        when(productService.findAllProducts()).thenReturn(sampleProducts);

        mockMvc.perform(get("/api/products/report-generator")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=products.csv"))
                .andExpect(content().contentType("text/csv"));

        verify(productService, times(1)).findAllProducts();
    }
}
