package com.moaresoliveira.couponapi.infrastructure.persistence.repository;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.exception.CouponNotFoundException;
import com.moaresoliveira.couponapi.domain.coupon.repository.CouponRepository;
import com.moaresoliveira.couponapi.infrastructure.persistence.entity.CouponEntity;
import com.moaresoliveira.couponapi.infrastructure.persistence.mapper.CouponPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CouponRepositoryAdapter implements CouponRepository {

    private final JpaCouponRepository jpaCouponRepository;
    private final CouponPersistenceMapper couponMapper;

    @Override
    public Coupon save(Coupon coupon) {
        CouponEntity couponEntity = couponMapper.fromDomain(coupon);
        jpaCouponRepository.save(couponEntity);

        return couponMapper.toDomain(couponEntity);
    }

    @Override
    public Coupon findById(UUID id) {
        return jpaCouponRepository.findById(id)
                .map(couponMapper::toDomain)
                .orElseThrow(CouponNotFoundException::new);
    }
}
