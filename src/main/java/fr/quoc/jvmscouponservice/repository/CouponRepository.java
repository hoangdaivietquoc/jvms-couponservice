package fr.quoc.jvmscouponservice.repository;

import fr.quoc.jvmscouponservice.entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponRepository extends JpaRepository<Coupon, Long> {
    public Coupon findByCode(String code);
}
