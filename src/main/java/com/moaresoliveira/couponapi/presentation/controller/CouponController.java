package com.moaresoliveira.couponapi.presentation.controller;

import com.moaresoliveira.couponapi.application.coupon.usecase.create.CreateCouponCommand;
import com.moaresoliveira.couponapi.application.coupon.usecase.create.CreateCouponUseCase;
import com.moaresoliveira.couponapi.application.coupon.usecase.delete.DeleteCouponUseCase;
import com.moaresoliveira.couponapi.application.coupon.usecase.find.FindCouponByIdUseCase;
import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.presentation.mapper.CouponPresentationMapper;
import com.moaresoliveira.couponapi.presentation.request.CreateCouponRequest;
import com.moaresoliveira.couponapi.presentation.response.CouponResponse;
import com.moaresoliveira.couponapi.presentation.swagger.CreateCoupon;
import com.moaresoliveira.couponapi.presentation.swagger.DeleteCoupon;
import com.moaresoliveira.couponapi.presentation.swagger.GetCoupon;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/coupon")
@RequiredArgsConstructor
@Tag(name = "Coupon Controller")
public class CouponController {

    private final CreateCouponUseCase createCouponUseCase;
    private final FindCouponByIdUseCase findCouponByIdUseCase;
    private final DeleteCouponUseCase deleteCouponUseCase;
    private final CouponPresentationMapper couponPresentationMapper;

    @CreateCoupon
    @PostMapping
    public ResponseEntity<CouponResponse> createCoupon(@Valid @RequestBody CreateCouponRequest couponRequest) {
        CreateCouponCommand command = couponPresentationMapper.toCommand(couponRequest);
        Coupon coupon = createCouponUseCase.execute(command);
        return ResponseEntity.ok(couponPresentationMapper.toResponse(coupon));
    }

    @GetCoupon
    @GetMapping("/{id}")
    public ResponseEntity<CouponResponse> getCouponResponse(@PathVariable UUID id) {
        Coupon coupon = findCouponByIdUseCase.execute(id);
        return ResponseEntity.ok(couponPresentationMapper.toResponse(coupon));
    }

    @DeleteCoupon
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCouponResponse(@PathVariable UUID id) {
        deleteCouponUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

}
