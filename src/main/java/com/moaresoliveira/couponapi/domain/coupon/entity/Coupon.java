package com.moaresoliveira.couponapi.domain.coupon.entity;

import com.moaresoliveira.couponapi.domain.coupon.enums.CouponStatus;
import com.moaresoliveira.couponapi.domain.coupon.exception.CouponAlreadyDeletedException;
import com.moaresoliveira.couponapi.domain.coupon.exception.InvalidDescriptionException;
import com.moaresoliveira.couponapi.domain.coupon.exception.InvalidExpirationDateException;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.CouponCode;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.DiscountValue;

import java.time.LocalDateTime;
import java.util.UUID;

public class Coupon {

    private UUID id;
    private CouponCode code;
    private String description;
    private DiscountValue discountValue;
    private CouponStatus status;

    private boolean published;
    private boolean deleted;
    private boolean redeemed;

    private LocalDateTime createdAt;
    private LocalDateTime expirationDate;
    private LocalDateTime deletedAt;

    private Coupon() {}

   
   
   
    public static Coupon create(
            CouponCode code,
            String description,
            DiscountValue discountValue,
            LocalDateTime expirationDate,
            boolean published) {

        Coupon coupon = new Coupon();
        coupon.code = code;
        coupon.description = description;
        coupon.discountValue = discountValue;
        coupon.expirationDate = expirationDate;
        coupon.published = published;
        coupon.status = CouponStatus.ACTIVE;
        coupon.deleted = false;
        coupon.redeemed = false;
        coupon.createdAt = LocalDateTime.now();
        coupon.validateConstraints();
        return coupon;
    }

   
   
   
    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private UUID id;
        private CouponCode code;
        private String description;
        private DiscountValue discountValue;
        private LocalDateTime expirationDate;
        private boolean published;
        private boolean deleted;
        private boolean redeemed;
        private CouponStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime deletedAt;

        private Builder() {}

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder code(CouponCode code) { this.code = code; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder discountValue(DiscountValue discountValue) { this.discountValue = discountValue; return this; }
        public Builder expirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; return this; }
        public Builder published(boolean published) { this.published = published; return this; }
        public Builder deleted(boolean deleted) { this.deleted = deleted; return this; }
        public Builder redeemed(boolean redeemed) { this.redeemed = redeemed; return this; }
        public Builder status(CouponStatus status) { this.status = status; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }

        public Coupon build() {
            Coupon coupon = new Coupon();
            coupon.id = this.id;
            coupon.code = this.code;
            coupon.description = this.description;
            coupon.discountValue = this.discountValue;
            coupon.expirationDate = this.expirationDate;
            coupon.published = this.published;
            coupon.deleted = this.deleted;
            coupon.redeemed = this.redeemed;
            coupon.status = this.status;
            coupon.createdAt = this.createdAt;
            coupon.deletedAt = this.deletedAt;
            return coupon;
        }
    }

   
   
   
    public void delete() {
        if(this.deleted) {
            throw new CouponAlreadyDeletedException();
        }
        this.deleted = true;
        this.status = CouponStatus.DELETED;
        this.deletedAt = LocalDateTime.now();
    }

    public void refreshStatus() {
        if(this.deleted) {
            this.status = CouponStatus.DELETED;
            return;
        }
        if(this.expirationDate == null || this.expirationDate.isBefore(LocalDateTime.now())) {
            this.status = CouponStatus.INACTIVE;
            return;
        }
        this.status = CouponStatus.ACTIVE;
    }

    private void validateConstraints() {
        if(expirationDate == null || expirationDate.isBefore(createdAt)) {
            throw new InvalidExpirationDateException();
        }
        if(description == null || description.isBlank() || description.length() > 500) {
            throw new InvalidDescriptionException();
        }
    }

   
   
   
    public UUID getId() { return id; }
    public CouponCode getCode() { return code; }
    public String getDescription() { return description; }
    public DiscountValue getDiscountValue() { return discountValue; }
    public LocalDateTime getExpirationDate() { return expirationDate; }
    public CouponStatus getStatus() { return status; }
    public boolean isPublished() { return published; }
    public boolean isDeleted() { return deleted; }
    public boolean isRedeemed() { return redeemed; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getDeletedAt() { return deletedAt; }

   
   
   
    public void setPublished(boolean published) { this.published = published; }
    public void setRedeemed(boolean redeemed) { this.redeemed = redeemed; }
}
