package com.example.securecustomerapi.entity;

// --- CHÚ Ý QUAN TRỌNG ---
// Nếu dòng dưới bị đỏ, hãy đổi 'jakarta' thành 'javax'
// Ví dụ: import javax.persistence.*;
import jakarta.persistence.*; 

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String phone;
    private String address;

    // --- Constructor không tham số (Bắt buộc) ---
    public Customer() {
    }

    // --- Constructor đầy đủ tham số ---
    public Customer(Long id, String fullName, String email, String phone, String address) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    // --- Getter và Setter (Viết thủ công vì không dùng Lombok) ---
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}