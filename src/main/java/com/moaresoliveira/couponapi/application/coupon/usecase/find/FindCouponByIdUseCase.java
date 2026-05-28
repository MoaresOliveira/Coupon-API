package com.moaresoliveira.couponapi.application.coupon.usecase.find;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;

import java.util.UUID;

public interface FindCouponByIdUseCase {

    Coupon execute(UUID id);

}
