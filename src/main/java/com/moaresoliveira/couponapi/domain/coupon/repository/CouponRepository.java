package com.moaresoliveira.couponapi.domain.coupon.repository;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;

import java.util.UUID;

public interface CouponRepository {

    Coupon save(Coupon coupon);

    Coupon findById(UUID id);

}
