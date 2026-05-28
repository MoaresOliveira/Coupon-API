package com.moaresoliveira.couponapi.application.coupon.usecase.find;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FindCouponByIdService implements FindCouponByIdUseCase {

    private final CouponRepository couponRepository;

    @Override
    public Coupon execute(UUID id) {
        Coupon coupon = couponRepository.findById(id);
        coupon.refreshStatus();
        return coupon;
    }

}
