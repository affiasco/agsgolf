package com.fiasco.agsproducts.controller;

import com.fiasco.agsproducts.entity.AdminUser;
import com.fiasco.agsproducts.service.AdminService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AdminController.class)
@WithMockUser(username = "admin", roles = "ADMIN")
public class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AdminService adminService;

    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        objectMapper = new ObjectMapper();
    }

    @Test
    public void testGetAllAdmins() throws Exception {
        AdminUser adminUser1 = new AdminUser(1L, "admin1", "password1");
        AdminUser adminUser2 = new AdminUser(2L, "admin2", "password2");
        when(adminService.findAllAdmins()).thenReturn(Arrays.asList(adminUser1, adminUser2));

        mockMvc.perform(get("/api/admin"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value("admin1"))
                .andExpect(jsonPath("$[1].username").value("admin2"));

    }

    @Test
    public void testAddAdmin() throws Exception {
        AdminUser newAdmin = new AdminUser(3L, "admin3", "password3");
        newAdmin.setRole("ROLE_ADMIN");
        when(adminService.saveAdmin(any(AdminUser.class))).thenReturn(newAdmin);

        mockMvc.perform(post("/api/admin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newAdmin))
                        .with(csrf()))  // Add CSRF token to the request
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("admin3"));
    }

    @Test
    public void testDeleteAdmin() throws Exception {
        AdminUser existingAdmin = new AdminUser(1L, "admin1", "password1");
        when(adminService.findAdminById(1L)).thenReturn(Optional.of(existingAdmin));

        mockMvc.perform(delete("/api/admin/1")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Admin User deleted successfully"));

        verify(adminService, times(1)).deleteAdminById(1L);
    }
}
