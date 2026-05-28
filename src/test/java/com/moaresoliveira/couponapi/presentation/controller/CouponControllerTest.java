package com.moaresoliveira.couponapi.presentation.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.moaresoliveira.couponapi.application.coupon.usecase.create.CreateCouponCommand;
import com.moaresoliveira.couponapi.application.coupon.usecase.create.CreateCouponUseCase;
import com.moaresoliveira.couponapi.application.coupon.usecase.delete.DeleteCouponUseCase;
import com.moaresoliveira.couponapi.application.coupon.usecase.find.FindCouponByIdUseCase;
import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.exception.CouponNotFoundException;
import com.moaresoliveira.couponapi.presentation.mapper.CouponPresentationMapper;
import com.moaresoliveira.couponapi.presentation.request.CreateCouponRequest;
import com.moaresoliveira.couponapi.presentation.response.CouponResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CouponController.class)
class CouponControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @MockitoBean
    private CreateCouponUseCase createCouponUseCase;

    @MockitoBean
    private FindCouponByIdUseCase findCouponByIdUseCase;

    @MockitoBean
    private DeleteCouponUseCase deleteCouponUseCase;

    @MockitoBean
    private CouponPresentationMapper couponPresentationMapper;

    @Test
    @DisplayName("POST /coupon - Deve retornar 200 OK e o cupom criado")
    void createCoupon_ShouldReturnOk() throws Exception {
       
        CreateCouponRequest request = new CreateCouponRequest();
        request.setCode("PROM10");
        request.setDescription("Desconto de 10% para novos usuários");
        request.setDiscountValue(BigDecimal.TEN);
        request.setExpirationDate(LocalDateTime.now().plusDays(10));

        CreateCouponCommand command = new CreateCouponCommand(
                "PROM10", "Desconto de 10% para novos usuários",
                BigDecimal.TEN, LocalDateTime.now().plusDays(10), false
        );

        Coupon coupon = mock(Coupon.class);
        CouponResponse response = new CouponResponse();
        response.setId(UUID.randomUUID());
        response.setCode("PROM10");

        when(couponPresentationMapper.toCommand(any())).thenReturn(command);
        when(createCouponUseCase.execute(any(CreateCouponCommand.class))).thenReturn(coupon);
        when(couponPresentationMapper.toResponse(coupon)).thenReturn(response);

       
        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("PROM10"))
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    @DisplayName("GET /coupon/{id} - Deve retornar 200 OK quando encontrar o cupom")
    void getCoupon_ShouldReturnOk() throws Exception {
       
        UUID id = UUID.randomUUID();
        Coupon coupon = mock(Coupon.class);

        CouponResponse response = new CouponResponse();
        response.setId(id);
        response.setCode("PROM10");

        when(findCouponByIdUseCase.execute(id)).thenReturn(coupon);
        when(couponPresentationMapper.toResponse(coupon)).thenReturn(response);

       
        mockMvc.perform(get("/coupon/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.code").value("PROM10"));
    }

    @Test
    @DisplayName("DELETE /coupon/{id} - Deve retornar 204 No Content ao deletar")
    void deleteCoupon_ShouldReturnNoContent() throws Exception {
       
        UUID id = UUID.randomUUID();
        doNothing().when(deleteCouponUseCase).execute(any(UUID.class));

       
        mockMvc.perform(delete("/coupon/{id}", id))
                .andExpect(status().isNoContent());

        verify(deleteCouponUseCase, times(1)).execute(any(UUID.class));
    }

    @Test
    @DisplayName("GlobalExceptionHandler - CouponNotFoundException deve retornar 404 Not Found")
    void handleNotFoundException_ShouldReturnNotFound() throws Exception {
       
        UUID id = UUID.randomUUID();
        when(findCouponByIdUseCase.execute(id)).thenThrow(new CouponNotFoundException());

       
        mockMvc.perform(get("/coupon/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.reason").value("Not Found"))
                .andExpect(jsonPath("$.error").value("CouponNotFoundException"))
                .andExpect(jsonPath("$.message").value("Coupon not found with provided id"))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
