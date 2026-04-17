package org.example.ss10.dto;

import jakarta.validation.constraints.*;
import org.example.ss10.validation.CheckReturnDate;
import org.example.ss10.validation.CheckDateCollision;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * DTO nhận dữ liệu từ form đăng ký mượn
 * Áp dụng Bean Validation (SS08) + Custom Validator
 */
@CheckReturnDate   // Custom: Ngày trả phải sau ngày mượn (VAL-02)
@CheckDateCollision // Custom Bonus: Kiểm tra trùng lịch phòng Lab
public class BorrowRequestDTO {

    private Long equipmentId; // Hidden field

    @NotBlank(message = "Họ tên không được để trống")
    private String studentName;

    @NotBlank(message = "Mã sinh viên không được để trống")
    @Pattern(regexp = "^[A-Za-z]{2}\\d+$",
            message = "Mã SV phải bắt đầu bằng 2 chữ cái, theo sau là các chữ số (VD: HN001)")
    private String studentCode;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải lớn hơn hoặc bằng 1")
    private Integer quantity;

    @NotNull(message = "Ngày nhận không được để trống")
    @Future(message = "Ngày nhận phải sau ngày hôm nay")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate borrowDate;

    @NotNull(message = "Ngày trả không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate returnDate;

    @NotBlank(message = "Lý do mượn không được để trống")
    private String reason;

    public BorrowRequestDTO() {
    }

    // Getters & Setters
    public Long getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentCode() { return studentCode; }
    public void setStudentCode(String studentCode) { this.studentCode = studentCode; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LocalDate getBorrowDate() { return borrowDate; }
    public void setBorrowDate(LocalDate borrowDate) { this.borrowDate = borrowDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
