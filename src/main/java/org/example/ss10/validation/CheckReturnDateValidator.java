package org.example.ss10.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ss10.dto.BorrowRequestDTO;

/**
 * Validator cho @CheckReturnDate
 * Logic: returnDate phải isAfter(borrowDate)
 * Nếu sai → báo lỗi ở field returnDate
 */
public class CheckReturnDateValidator implements ConstraintValidator<CheckReturnDate, BorrowRequestDTO> {

    @Override
    public boolean isValid(BorrowRequestDTO dto, ConstraintValidatorContext context) {
        // Nếu 1 trong 2 ngày null → bỏ qua (để @NotNull xử lý)
        if (dto.getBorrowDate() == null || dto.getReturnDate() == null) {
            return true;
        }

        boolean isValid = dto.getReturnDate().isAfter(dto.getBorrowDate());

        if (!isValid) {
            // Tắt message mặc định, gán lỗi vào field returnDate
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Ngày trả phải sau ngày mượn")
                    .addPropertyNode("returnDate")
                    .addConstraintViolation();
        }

        return isValid;
    }
}
