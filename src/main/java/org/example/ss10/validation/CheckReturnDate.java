package org.example.ss10.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Custom Validator: Kiểm tra ngày trả phải sau ngày mượn (VAL-02)
 * Đặt trên CLASS vì cần so sánh 2 field (borrowDate vs returnDate)
 * Pattern từ SS08: Custom Annotation + ConstraintValidator
 */
@Documented
@Constraint(validatedBy = CheckReturnDateValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface CheckReturnDate {
    String message() default "Ngày trả phải sau ngày mượn";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
