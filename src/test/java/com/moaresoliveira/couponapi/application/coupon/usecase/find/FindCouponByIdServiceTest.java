package com.moaresoliveira.couponapi.application.coupon.usecase.find;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.repository.CouponRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindCouponByIdServiceTest {

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private FindCouponByIdService findCouponByIdService;

    @Test
    @DisplayName("Deve buscar o cupom, atualizar o status em memória e retornar sem salvar")
    void shouldFindAndRefreshCouponWithoutSaving() {
       
        UUID couponId = UUID.randomUUID();
        Coupon couponMock = mock(Coupon.class);

        when(couponRepository.findById(couponId)).thenReturn(couponMock);

       
        Coupon result = findCouponByIdService.execute(couponId);

       
        assertThat(result).isNotNull();
        verify(couponRepository, times(1)).findById(couponId);
        verify(couponMock, times(1)).refreshStatus();
        verify(couponRepository, never()).save(any());
    }
}
