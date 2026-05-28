package com.moaresoliveira.couponapi.application.coupon.usecase.delete;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteCouponService implements DeleteCouponUseCase {

    private final CouponRepository couponRepository;

    @Override
    public void execute(UUID id) {
        Coupon coupon = couponRepository.findById(id);
        coupon.delete();
        couponRepository.save(coupon);
    }
}
