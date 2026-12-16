package fr.quoc.jvmscouponservice.service;

import fr.quoc.jvmscouponservice.dto.CouponDto;
import fr.quoc.jvmscouponservice.entity.Coupon;
import fr.quoc.jvmscouponservice.repository.CouponRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
public class CouponService {

    private final CouponRepository couponRepository;

    public CouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    @Transactional
    public CouponDto createCoupon(CouponDto couponDto) {
        Coupon coupon = couponDto.toEntity();
        coupon.setId(null); // let the database generate the id
        return CouponDto.fromEntity(couponRepository.save(coupon));
    }

    public List<CouponDto> getAllCoupons() {
        return couponRepository.findAll().stream()
                .map(CouponDto::fromEntity)
                .toList();
    }

    public CouponDto getCouponById(Long id) {
        return CouponDto.fromEntity(findEntityById(id));
    }

    public CouponDto getCouponByCode(String code) {
        Coupon coupon = couponRepository.findByCode(code);
        if (coupon == null) {
            throw new NoSuchElementException("Coupon not found with code: " + code);
        }
        return CouponDto.fromEntity(coupon);
    }

    @Transactional
    public CouponDto updateCoupon(Long id, CouponDto couponDto) {
        Coupon existing = findEntityById(id);
        existing.setCode(couponDto.code());
        existing.setDiscount(couponDto.discount());
        existing.setExpDate(couponDto.expDate());
        return CouponDto.fromEntity(couponRepository.save(existing));
    }

    @Transactional
    public void deleteCoupon(Long id) {
        if (!couponRepository.existsById(id)) {
            throw new NoSuchElementException("Coupon not found with id: " + id);
        }
        couponRepository.deleteById(id);
    }

    private Coupon findEntityById(Long id) {
        return couponRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Coupon not found with id: " + id));
    }
}
