package org.example.ss10.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ss10.data.DataStore;
import org.example.ss10.dto.BorrowRequestDTO;
import org.example.ss10.model.Equipment;

/**
 * BONUS: Validator kiểm tra trùng lịch phòng Lab
 * Logic: Nếu thiết bị là LAB_ROOM, kiểm tra xem có BorrowRequest nào
 * cùng equipmentId mà khoảng ngày bị overlap không
 *
 * Overlap khi: existingStart <= newEnd && newStart <= existingEnd
 */
public class CheckDateCollisionValidator implements ConstraintValidator<CheckDateCollision, BorrowRequestDTO> {

    @Override
    public boolean isValid(BorrowRequestDTO dto, ConstraintValidatorContext context) {
        if (dto.getEquipmentId() == null || dto.getBorrowDate() == null || dto.getReturnDate() == null) {
            return true;
        }

        // Kiểm tra thiết bị có phải là phòng Lab không
        Equipment equipment = DataStore.findEquipmentById(dto.getEquipmentId());
        if (equipment == null || !"LAB_ROOM".equals(equipment.getCategory())) {
            return true; // Chỉ validate cho phòng Lab
        }

        // Kiểm tra overlap với các yêu cầu đã có
        boolean hasCollision = DataStore.borrowRequests.stream()
                .filter(req -> req.getEquipmentId().equals(dto.getEquipmentId()))
                .anyMatch(req ->
                        !req.getBorrowDate().isAfter(dto.getReturnDate()) &&
                        !dto.getBorrowDate().isAfter(req.getReturnDate())
                );

        if (hasCollision) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                            "Phòng Lab đã có người đăng ký trong khoảng thời gian này, vui lòng chọn ngày khác")
                    .addPropertyNode("borrowDate")
                    .addConstraintViolation();
        }

        return !hasCollision;
    }
}
