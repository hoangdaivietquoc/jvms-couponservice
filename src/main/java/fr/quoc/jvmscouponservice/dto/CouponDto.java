package fr.quoc.jvmscouponservice.dto;

import java.math.BigDecimal;

public record CouponDto(
        Long id,
        String code,
        BigDecimal discount,
        String expDate
) {
}
