package org.example.ss10.controller;

import org.example.ss10.data.DataStore;
import org.example.ss10.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Controller đăng nhập/đăng xuất
 * Sử dụng @SessionAttributes (SS09) để lưu thông tin user
 */
@Controller
@RequestMapping
@SessionAttributes("loginUser") // SS09: tự động lưu vào Session
public class LoginController {

    // Hiển thị form đăng nhập
    @GetMapping("/login")
    public String viewLogin(Model model) {
        model.addAttribute("loginUser", new User());
        return "login";
    }

    // Xử lý đăng nhập (giống SS09 AccountController)
    @PostMapping("/login")
    public String handleLogin(
            @ModelAttribute(name = "loginUser") User loginData,
            Model model
    ) {
        // Dùng stream filter tìm user match (SS09 pattern)
        User foundUser = DataStore.users.stream()
                .filter(u -> u.getUsername().equals(loginData.getUsername()) &&
                             u.getPassword().equals(loginData.getPassword()))
                .findFirst()
                .orElse(null);

        if (foundUser == null) {
            model.addAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
            model.addAttribute("loginUser", loginData);
            return "login";
        }

        // Đăng nhập thành công → lưu vào session
        model.addAttribute("loginUser", foundUser);

        // Nếu là Admin → chuyển đến trang admin
        if ("ADMIN".equals(foundUser.getRole())) {
            return "redirect:/admin";
        }

        return "redirect:/";
    }

    // Đăng xuất (SS09: SessionStatus.setComplete())
    @GetMapping("/logout")
    public String logout(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "redirect:/";
    }
}
