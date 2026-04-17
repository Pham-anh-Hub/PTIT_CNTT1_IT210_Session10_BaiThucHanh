package org.example.ss10.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.example.ss10.data.DataStore;
import org.example.ss10.dto.EquipmentDTO;
import org.example.ss10.model.Equipment;
import org.example.ss10.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;

/**
 * Controller quản lý Admin (REQ-A01, REQ-A02)
 * Kiểm tra session login (SS09) trước khi cho truy cập
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    // Đường dẫn lưu ảnh upload (giống pattern SS07)
    // TODO: Điều chỉnh đường dẫn phù hợp với máy của bạn
    private static final String UPLOAD_DIR =
            "D:\\Java Web\\HN_K24_CNTT1_JAVA_WEB_APPLICATION-\\ss10\\src\\main\\webapp\\images\\";

    // Kiểm tra đã đăng nhập Admin chưa
    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        return user != null && "ADMIN".equals(user.getRole());
    }

    // Dashboard Admin
    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("totalEquipment", DataStore.equipmentList.size());
        model.addAttribute("totalRequests", DataStore.borrowRequests.size());
        model.addAttribute("pendingRequests",
                DataStore.borrowRequests.stream()
                        .filter(r -> "PENDING".equals(r.getStatus())).count());
        return "admin/dashboard";
    }

    // REQ-A01: Danh sách thiết bị
    @GetMapping("/equipment")
    public String equipmentList(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("equipmentList", DataStore.equipmentList);
        return "admin/equipment-list";
    }

    // Form thêm thiết bị mới
    @GetMapping("/equipment/add")
    public String viewAddEquipment(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("equipmentDTO", new EquipmentDTO());
        return "admin/equipment-form";
    }

    // Xử lý thêm thiết bị + upload ảnh (SS07 pattern)
    @PostMapping("/equipment/add")
    public String handleAddEquipment(
            @Valid @ModelAttribute(name = "equipmentDTO") EquipmentDTO dto,
            BindingResult result,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        if (result.hasErrors()) {
            return "admin/equipment-form";
        }

        // Xử lý upload ảnh (SS07)
        String fileName = "default.jpg";
        MultipartFile file = dto.getImage();

        if (file != null && !file.isEmpty()) {
            fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File uploadFile = new File(UPLOAD_DIR + fileName);

            try {
                file.transferTo(uploadFile);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        // Chuyển DTO → Model (SS07 pattern)
        Equipment newEquipment = new Equipment(
                DataStore.getNextEquipmentId(),
                dto.getName(),
                dto.getCategory(),
                fileName,
                dto.getTotalQuantity(),
                dto.getTotalQuantity(), // available = total khi mới thêm
                dto.getDescription()
        );

        DataStore.equipmentList.add(newEquipment);

        redirectAttributes.addFlashAttribute("successMessage",
                "Thêm thiết bị \"" + dto.getName() + "\" thành công!");

        return "redirect:/admin/equipment";
    }

    // REQ-A02: Xem danh sách yêu cầu mượn
    @GetMapping("/requests")
    public String requestList(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("requestList", DataStore.borrowRequests);
        return "admin/request-list";
    }

    // Duyệt yêu cầu mượn
    @GetMapping("/requests/approve/{id}")
    public String approveRequest(
            @PathVariable(name = "id") Long requestId,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        DataStore.borrowRequests.stream()
                .filter(r -> r.getId().equals(requestId))
                .findFirst()
                .ifPresent(r -> r.setStatus("APPROVED"));

        redirectAttributes.addFlashAttribute("successMessage", "Đã duyệt yêu cầu #" + requestId);
        return "redirect:/admin/requests";
    }
}
