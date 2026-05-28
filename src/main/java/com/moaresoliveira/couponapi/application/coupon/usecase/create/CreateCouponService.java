package com.moaresoliveira.couponapi.application.coupon.usecase.create;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.repository.CouponRepository;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.CouponCode;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.DiscountValue;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCouponService implements CreateCouponUseCase {

    private final CouponRepository couponRepository;

    @Override
    public Coupon execute(CreateCouponCommand command) {
        Coupon coupon = Coupon.create(
                new CouponCode(command.code()),
                command.description(),
                new DiscountValue(command.discountValue()),
                command.expirationDate(),
                command.published()
        );
        return couponRepository.save(coupon);
    }

}
