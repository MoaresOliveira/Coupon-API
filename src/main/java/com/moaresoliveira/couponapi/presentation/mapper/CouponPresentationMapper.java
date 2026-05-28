package com.moaresoliveira.couponapi.presentation.mapper;

import com.moaresoliveira.couponapi.application.coupon.usecase.create.CreateCouponCommand;
import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.presentation.request.CreateCouponRequest;
import com.moaresoliveira.couponapi.presentation.response.CouponResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CouponPresentationMapper {

    CreateCouponCommand toCommand(CreateCouponRequest request);

    @Mapping(target = "code", source = "code.value")
    @Mapping(target = "discountValue", source = "discountValue.value")
    CouponResponse toResponse(Coupon coupon);
}
