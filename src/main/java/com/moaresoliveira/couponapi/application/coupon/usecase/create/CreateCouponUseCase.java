package com.moaresoliveira.couponapi.application.coupon.usecase.create;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;

public interface CreateCouponUseCase {

    Coupon execute(CreateCouponCommand command);

}
