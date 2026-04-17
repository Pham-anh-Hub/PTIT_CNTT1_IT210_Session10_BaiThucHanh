package org.example.ss10.controller;

import jakarta.validation.Valid;
import org.example.ss10.data.DataStore;
import org.example.ss10.dto.BorrowRequestDTO;
import org.example.ss10.model.BorrowRequest;
import org.example.ss10.model.Equipment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

/**
 * Controller xử lý form đăng ký mượn thiết bị (REQ-S02)
 * Kết hợp: @ModelAttribute (SS07) + @Valid + BindingResult (SS08) + RedirectAttributes (SS09 Bonus)
 */
@Controller
@RequestMapping("/borrow")
public class BorrowController {

    // Hiển thị form đăng ký mượn cho 1 thiết bị
    // URL: /borrow/form/1
    @GetMapping("/form/{equipmentId}")
    public String viewBorrowForm(
            @PathVariable(name = "equipmentId") Long equipmentId,
            Model model
    ) {
        Equipment equipment = DataStore.findEquipmentById(equipmentId);

        if (equipment == null) {
            return "redirect:/";
        }

        BorrowRequestDTO dto = new BorrowRequestDTO();
        dto.setEquipmentId(equipmentId);

        // Nếu là phòng Lab → mặc định số lượng = 1
        if ("LAB_ROOM".equals(equipment.getCategory())) {
            dto.setQuantity(1);
        }

        model.addAttribute("borrowDTO", dto);
        model.addAttribute("equipment", equipment);
        return "borrow-form";
    }

    // Xử lý submit form đăng ký mượn
    @PostMapping("/submit")
    public String handleBorrowSubmit(
            @Valid @ModelAttribute(name = "borrowDTO") BorrowRequestDTO dto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes // Bonus 2: Flash message
    ) {
        Equipment equipment = DataStore.findEquipmentById(dto.getEquipmentId());

        if (equipment == null) {
            return "redirect:/";
        }

        // VAL-03: Kiểm tra số lượng không vượt quá tồn kho
        // Dùng rejectValue() để thêm lỗi thủ công vào BindingResult (SS08)
        if (dto.getQuantity() != null && dto.getQuantity() > equipment.getAvailable()) {
            result.rejectValue("quantity", "error.quantity",
                    "Số lượng vượt quá tồn kho (còn " + equipment.getAvailable() + " thiết bị)");
        }

        // Nếu có lỗi validation → trả về form giữ nguyên data (VAL-05)
        if (result.hasErrors()) {
            model.addAttribute("equipment", equipment);
            return "borrow-form";
        }

        // Chuyển đổi DTO → Model (pattern từ SS07)
        BorrowRequest newRequest = new BorrowRequest(
                DataStore.getNextBorrowRequestId(),
                dto.getEquipmentId(),
                equipment.getName(),
                dto.getStudentName(),
                dto.getStudentCode(),
                dto.getEmail(),
                dto.getQuantity(),
                dto.getBorrowDate(),
                dto.getReturnDate(),
                dto.getReason(),
                LocalDateTime.now(),
                "PENDING"
        );

        // Thêm vào danh sách
        DataStore.borrowRequests.add(newRequest);

        // Giảm số lượng tồn kho
        equipment.setAvailable(equipment.getAvailable() - dto.getQuantity());

        // Bonus 2: Flash Attribute - hiện thông báo thành công sau redirect
        redirectAttributes.addFlashAttribute("successMessage",
                "🎉 Đăng ký mượn \"" + equipment.getName() + "\" thành công! Mã yêu cầu: #" + newRequest.getId());

        return "redirect:/";
    }
}
