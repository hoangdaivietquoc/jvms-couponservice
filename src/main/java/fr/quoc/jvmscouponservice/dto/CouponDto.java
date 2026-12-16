package fr.quoc.jvmscouponservice.dto;

import fr.quoc.jvmscouponservice.entity.Coupon;

import java.math.BigDecimal;

public record CouponDto(
        Long id,
        String code,
        BigDecimal discount,
        String expDate
) {

    public static CouponDto fromEntity(Coupon coupon) {
        return new CouponDto(
                coupon.getId(),
                coupon.getCode(),
                coupon.getDiscount(),
                coupon.getExpDate()
        );
    }

    public Coupon toEntity() {
        return new Coupon(id, code, discount, expDate);
    }
}
