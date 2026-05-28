package com.moaresoliveira.couponapi.infrastructure.persistence.mapper;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.CouponCode;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.DiscountValue;
import com.moaresoliveira.couponapi.infrastructure.persistence.entity.CouponEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CouponPersistenceMapper {

    default Coupon toDomain(CouponEntity entity) {
        if (entity == null) return null;
        return Coupon.builder()
                .id(entity.getId())
                .code(entity.getCode() != null ? new CouponCode(entity.getCode()) : null)
                .description(entity.getDescription())
                .discountValue(entity.getDiscountValue() != null ? new DiscountValue(entity.getDiscountValue()) : null)
                .expirationDate(entity.getExpirationDate())
                .published(entity.isPublished())
                .deleted(entity.isDeleted())
                .redeemed(entity.isRedeemed())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .deletedAt(entity.getDeletedAt())
                .build();
    }

   
    @Mapping(target = "code", source = "code.value")
    @Mapping(target = "discountValue", source = "discountValue.value")
    CouponEntity fromDomain(Coupon coupon);
}
