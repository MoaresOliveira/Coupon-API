package com.moaresoliveira.couponapi.infrastructure.persistence.repository;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.enums.CouponStatus;
import com.moaresoliveira.couponapi.domain.coupon.exception.CouponNotFoundException;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.CouponCode;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.DiscountValue;
import com.moaresoliveira.couponapi.infrastructure.persistence.entity.CouponEntity;
import com.moaresoliveira.couponapi.infrastructure.persistence.mapper.CouponPersistenceMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CouponRepositoryAdapterTest {

    @Mock
    private JpaCouponRepository jpaCouponRepository;

    @Mock
    private CouponPersistenceMapper couponMapper;

    @InjectMocks
    private CouponRepositoryAdapter repositoryAdapter;

    @Test
    @DisplayName("Deve salvar um cupom")
    void shouldSaveCoupon() {

       
        Coupon coupon = Coupon.builder()
                .code(new CouponCode("ABC123"))
                .discountValue(new DiscountValue(BigDecimal.TEN))
                .status(CouponStatus.ACTIVE)
                .build();

        CouponEntity couponEntity = new CouponEntity();

        when(couponMapper.fromDomain(coupon)).thenReturn(couponEntity);
        when(jpaCouponRepository.save(couponEntity)).thenReturn(couponEntity);
        when(couponMapper.toDomain(couponEntity)).thenReturn(coupon);

       
        Coupon result = repositoryAdapter.save(coupon);

       
        assertThat(result).isNotNull();
        verify(couponMapper).fromDomain(coupon);
        verify(jpaCouponRepository).save(couponEntity);
        verify(couponMapper).toDomain(couponEntity);
    }

    @Test
    @DisplayName("Deve buscar cupom por ID")
    void shouldFindCouponById() {

       
        UUID id = UUID.randomUUID();
        CouponEntity couponEntity = new CouponEntity();
        Coupon coupon = Coupon.builder().id(id).status(CouponStatus.ACTIVE).build();

        when(jpaCouponRepository.findById(id)).thenReturn(Optional.of(couponEntity));
        when(couponMapper.toDomain(couponEntity)).thenReturn(coupon);

       
        Coupon result = repositoryAdapter.findById(id);

       
        assertThat(result).isNotNull();
        verify(jpaCouponRepository).findById(id);
        verify(couponMapper).toDomain(couponEntity);
    }

    @Test
    @DisplayName("Deve lançar exceção quando cupom não existir")
    void shouldThrowExceptionWhenCouponNotFound() {

       
        UUID id = UUID.randomUUID();

        when(jpaCouponRepository.findById(id)).thenReturn(Optional.empty());

       
        assertThrows(CouponNotFoundException.class, () -> repositoryAdapter.findById(id));

        verify(jpaCouponRepository).findById(id);
        verify(couponMapper, never()).toDomain(any(CouponEntity.class));
    }
}
