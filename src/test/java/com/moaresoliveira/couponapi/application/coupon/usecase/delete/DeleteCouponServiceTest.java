package com.moaresoliveira.couponapi.application.coupon.usecase.delete;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.exception.CouponAlreadyDeletedException;
import com.moaresoliveira.couponapi.domain.coupon.repository.CouponRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteCouponServiceTest {

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private DeleteCouponService deleteCouponService;

    @Test
    @DisplayName("Deve deletar um cupom com sucesso mudando seu estado interno")
    void shouldDeleteCouponSuccessfully() {
       
        UUID couponId = UUID.randomUUID();
        Coupon couponMock = mock(Coupon.class);

        when(couponRepository.findById(couponId)).thenReturn(couponMock);

       
        deleteCouponService.execute(couponId);

       
        verify(couponRepository, times(1)).findById(couponId);
        verify(couponMock, times(1)).delete();
        verify(couponRepository, times(1)).save(couponMock);
    }

    @Test
    @DisplayName("Deve propagar erro se o cupom já estiver deletado")
    void shouldPropagateExceptionWhenCouponAlreadyDeleted() {
       
        UUID couponId = UUID.randomUUID();
        Coupon couponMock = mock(Coupon.class);

        when(couponRepository.findById(couponId)).thenReturn(couponMock);
        doThrow(new CouponAlreadyDeletedException()).when(couponMock).delete();

       
        assertThatThrownBy(() -> deleteCouponService.execute(couponId))
                .isInstanceOf(CouponAlreadyDeletedException.class);

       
        verify(couponRepository, never()).save(couponMock);
    }
}