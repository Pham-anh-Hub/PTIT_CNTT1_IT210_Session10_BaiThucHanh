package org.example.ss10.controller;

import org.example.ss10.data.DataStore;
import org.example.ss10.model.Equipment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping
public class HomeController {

    // Trang chủ - Hiển thị danh mục thiết bị (REQ-S01)
    @GetMapping
    public String home(Model model) {
        model.addAttribute("equipmentList", DataStore.equipmentList);

        // Phân loại để hiển thị riêng
        List<Equipment> devices = DataStore.equipmentList.stream()
                .filter(e -> "DEVICE".equals(e.getCategory()))
                .collect(Collectors.toList());
        List<Equipment> labRooms = DataStore.equipmentList.stream()
                .filter(e -> "LAB_ROOM".equals(e.getCategory()))
                .collect(Collectors.toList());

        model.addAttribute("devices", devices);
        model.addAttribute("labRooms", labRooms);

        return "home";
    }
}
