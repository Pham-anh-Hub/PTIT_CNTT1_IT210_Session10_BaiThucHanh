package org.example.ss10.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class BorrowRequest {
    private Long id;
    private Long equipmentId;
    private String equipmentName;  // Lưu tên thiết bị để hiển thị
    private String studentName;
    private String studentCode;
    private String email;
    private Integer quantity;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private String reason;
    private LocalDateTime createdAt;
    private String status; // PENDING, APPROVED, RETURNED

    public BorrowRequest() {
    }

    public BorrowRequest(Long id, Long equipmentId, String equipmentName, String studentName,
                         String studentCode, String email, Integer quantity,
                         LocalDate borrowDate, LocalDate returnDate, String reason,
                         LocalDateTime createdAt, String status) {
        this.id = id;
        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.studentName = studentName;
        this.studentCode = studentCode;
        this.email = email;
        this.quantity = quantity;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.reason = reason;
        this.createdAt = createdAt;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }

    public String getEquipmentName() { return equipmentName; }
    public void setEquipmentName(String equipmentName) { this.equipmentName = equipmentName; }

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

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
