package org.example.ss10.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * BONUS: Custom Validator kiểm tra trùng lịch phòng Lab
 * Khi đăng ký mượn phòng Lab, kiểm tra khoảng thời gian có bị overlap không
 */
@Documented
@Constraint(validatedBy = CheckDateCollisionValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface CheckDateCollision {
    String message() default "Phòng Lab đã có người đăng ký trong khoảng thời gian này";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
