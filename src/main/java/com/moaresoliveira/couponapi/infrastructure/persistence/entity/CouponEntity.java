package com.moaresoliveira.couponapi.infrastructure.persistence.entity;

import com.moaresoliveira.couponapi.domain.coupon.enums.CouponStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "coupons")
public class CouponEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String code;
    @Column(length = 500)
    private String description;
    private BigDecimal discountValue;
    private LocalDateTime expirationDate;
    @Enumerated(EnumType.STRING)
    private CouponStatus status;

    private boolean published;
    private boolean deleted;
    private boolean redeemed;

    private LocalDateTime deletedAt;
    @CreationTimestamp
    private LocalDateTime createdAt;

}
