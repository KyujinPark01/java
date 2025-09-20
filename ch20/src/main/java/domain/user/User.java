package domain.user;

import java.io.Serializable;
import java.time.LocalDateTime;

public class User implements Serializable {
    private long id;
    private String email;
    private String name;
    private String password;
    private String phoneNumber;
    private Role role;
    private int grade;
    private String major;
    private LocalDateTime createdAt;

    public User(String email, String name, String password, String phoneNumber, Role role, int grade, String major, LocalDateTime createdAt) {
        this.email = email;
        this.name = name;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.grade = grade;
        this.major = major;
        this.createdAt = createdAt;
    }

    public User(String email, String name, String phoneNumber, Role role, int grade, String major, LocalDateTime createdAt) {
        this.email = email;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.grade = grade;
        this.major = major;
        this.createdAt = createdAt;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Role getRole() {
        return role;
    }

    public int getGrade() {
        return grade;
    }

    public String getMajor() {
        return major;
    }

    public String getPassword() {
        return password;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", role=" + role +
                ", grade=" + grade +
                ", major='" + major + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}