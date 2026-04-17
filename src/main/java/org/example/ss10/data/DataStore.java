package org.example.ss10.data;

import org.example.ss10.model.BorrowRequest;
import org.example.ss10.model.Equipment;
import org.example.ss10.model.User;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Lưu trữ dữ liệu in-memory (giống pattern List<> static trong SS07-SS09)
 * Không dùng Database - chỉ dùng List<> để lưu tạm
 */
public class DataStore {

    // ======== DANH SÁCH THIẾT BỊ MẪU (10 thiết bị) ========
    public static List<Equipment> equipmentList = new ArrayList<>(Arrays.asList(
            new Equipment(1L, "Màn hình Dell 24 inch", "DEVICE",
                    "Dell-20inch.png", 10, 8,
                    "Màn hình rời Dell 24 inch Full HD, cổng HDMI/VGA"),
            new Equipment(2L, "Cáp HDMI 2.0", "DEVICE",
                    "caphdmi.jpg", 30, 25,
                    "Cáp HDMI 2.0 dài 1.5m, hỗ trợ 4K@60Hz"),
            new Equipment(3L, "Arduino Uno R3", "DEVICE",
                    "UNO-R3.jpg", 20, 15,
                    "Board mạch Arduino Uno R3 chính hãng, kèm cáp USB"),
            new Equipment(4L, "Raspberry Pi 4 Model B", "DEVICE",
                    "combo-raspberry-pi-4.png", 10, 7,
                    "Raspberry Pi 4 Model B 4GB RAM, kèm nguồn và vỏ case"),
            new Equipment(5L, "Bộ linh kiện điện tử cơ bản", "DEVICE",
                    "linhkiendientucoban.png", 15, 12,
                    "Bộ kit gồm breadboard, LED, điện trở, dây nối, cảm biến"),
            new Equipment(6L, "Webcam Logitech C920", "DEVICE",
                    "webcam.jpg", 8, 5,
                    "Webcam Full HD 1080p, tích hợp micro, tự động lấy nét"),
            new Equipment(7L, "Bàn phím cơ Gaming", "DEVICE",
                    "ban-phim-co-day-gaming-rapoo-v50s-1-750x500.jpg", 12, 10,
                    "Bàn phím cơ switch Blue, layout fullsize, đèn RGB"),
            new Equipment(8L, "Phòng Lab A101", "LAB_ROOM",
                    "phonglab1.jpg", 1, 1,
                    "Phòng thực hành 30 máy, máy chiếu, điều hoà"),
            new Equipment(9L, "Phòng Lab B202", "LAB_ROOM",
                    "phonglab2jpg.jpg", 1, 1,
                    "Phòng thực hành 25 máy, bảng thông minh, điều hoà"),
            new Equipment(10L, "Phòng Lab C303", "LAB_ROOM",
                    "phonglab3.png", 1, 1,
                    "Phòng thực hành IoT chuyên dụng, 20 máy, thiết bị IoT")
    ));

    // ======== DANH SÁCH YÊU CẦU MƯỢN (6 mẫu: 2 APPROVED + 4 PENDING) ========
    public static List<BorrowRequest> borrowRequests = new ArrayList<>(Arrays.asList(
            // 2 yêu cầu đã duyệt
            new BorrowRequest(1L, 1L, "Màn hình Dell 24 inch",
                    "Lê Phương Linh", "B24STCN100", "lephuonglinh@gmail.com",
                    2, LocalDate.of(2026, 1, 15), LocalDate.of(2026, 2, 15),
                    "Mượn màn hình để làm đồ án môn Lập trình Web, cần 2 màn hình cho nhóm 4 người",
                    LocalDateTime.of(2026, 1, 10, 9, 30), "APPROVED"),
            new BorrowRequest(2L, 3L, "Arduino Uno R3",
                    "Lê Phú Toàn", "B24STCN101", "lephutoan@gmail.com",
                    3, LocalDate.of(2026, 2, 5), LocalDate.of(2026, 3, 5),
                    "Nhóm em cần Arduino để thực hành môn IoT, làm project cảm biến nhiệt độ",
                    LocalDateTime.of(2026, 2, 1, 14, 15), "APPROVED"),
            // 4 yêu cầu đang chờ duyệt
            new BorrowRequest(3L, 8L, "Phòng Lab A101",
                    "Phạm Phương Anh", "B24STCN102", "phamphuonganh@gmail.com",
                    1, LocalDate.of(2026, 4, 20), LocalDate.of(2026, 4, 20),
                    "Đăng ký phòng Lab để ôn tập nhóm chuẩn bị thi cuối kỳ môn Cơ sở dữ liệu",
                    LocalDateTime.of(2026, 4, 15, 10, 0), "PENDING"),
            new BorrowRequest(4L, 6L, "Webcam Logitech C920",
                    "Trần Đang Việt", "B24STCN103", "trandangviet@gmail.com",
                    1, LocalDate.of(2026, 4, 22), LocalDate.of(2026, 5, 10),
                    "Cần webcam để quay video thuyết trình bài tập lớn môn Kỹ năng mềm",
                    LocalDateTime.of(2026, 4, 16, 8, 45), "PENDING"),
            new BorrowRequest(5L, 4L, "Raspberry Pi 4 Model B",
                    "Lê Tiến Đức", "B24STCN104", "letienduc@gmail.com",
                    2, LocalDate.of(2026, 4, 25), LocalDate.of(2026, 5, 25),
                    "Mượn Raspberry Pi để làm project môn Hệ thống nhúng, xây dựng hệ thống smart home mini",
                    LocalDateTime.of(2026, 4, 17, 11, 20), "PENDING"),
            new BorrowRequest(6L, 9L, "Phòng Lab B202",
                    "Phùng Văn Vượng", "B24STCN105", "phungvanvuong@gmail.com",
                    1, LocalDate.of(2026, 5, 3), LocalDate.of(2026, 5, 3),
                    "Xin đăng ký phòng Lab để tổ chức buổi workshop chia sẻ kiến thức Spring Boot cho CLB lập trình",
                    LocalDateTime.of(2026, 4, 17, 13, 0), "PENDING")
    ));

    // ======== DANH SÁCH TÀI KHOẢN ========
    public static List<User> users = new ArrayList<>(Arrays.asList(
            new User(1L, "Admin Lab CNTT", "admin", "123456", "ADMIN")
    ));

    // ======== UTILITY METHODS ========

    // Tìm thiết bị theo ID
    public static Equipment findEquipmentById(Long id) {
        return equipmentList.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Lấy ID tiếp theo cho thiết bị
    public static Long getNextEquipmentId() {
        Equipment max = equipmentList.stream()
                .max(Comparator.comparingLong(Equipment::getId))
                .orElse(null);
        return max == null ? 1L : max.getId() + 1;
    }

    // Lấy ID tiếp theo cho yêu cầu mượn
    public static Long getNextBorrowRequestId() {
        BorrowRequest max = borrowRequests.stream()
                .max(Comparator.comparingLong(BorrowRequest::getId))
                .orElse(null);
        return max == null ? 1L : max.getId() + 1;
    }
}
