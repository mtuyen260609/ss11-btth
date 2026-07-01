package com.namvuong.candidate.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entity đại diện cho hồ sơ ứng viên trong cuộc thi Nam Vương.
 *
 * Các trường được thiết kế dựa trên tiêu chí của một cuộc thi sắc đẹp Nam giới:
 * - Thông tin cá nhân: fullName, dateOfBirth, hometown, nationality
 * - Thông số hình thể: height, weight, chest, waist, hips
 * - Hồ sơ nghề nghiệp: occupation, education, achievements, biography
 * - Thông tin thi đấu: contestantNumber, status
 * - Audit fields: createdAt, updatedAt (tự động quản lý)
 */
@Entity
@Table(name = "candidates")
public class Candidate {

    // =========================================================
    // Khóa chính
    // =========================================================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================================================
    // Thông tin cá nhân
    // =========================================================

    /**
     * Họ và tên đầy đủ của ứng viên.
     */
    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    /**
     * Ngày sinh - dùng LocalDate để tính tuổi chính xác, tránh lỗi múi giờ.
     */
    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    /**
     * Quê quán / Tỉnh thành đại diện.
     */
    @Column(name = "hometown", nullable = false, length = 100)
    private String hometown;

    /**
     * Quốc tịch của ứng viên (mặc định: Việt Nam).
     */
    @Column(name = "nationality", nullable = false, length = 50)
    private String nationality;

    // =========================================================
    // Thông số hình thể (Measurements)
    // =========================================================

    /**
     * Chiều cao tính bằng centimeter (cm).
     */
    @Column(name = "height", nullable = false)
    private Double height;

    /**
     * Cân nặng tính bằng kilogram (kg).
     */
    @Column(name = "weight", nullable = false)
    private Double weight;

    /**
     * Số đo ngực (cm) - Vòng 1.
     */
    @Column(name = "chest", nullable = false)
    private Integer chest;

    /**
     * Số đo eo (cm) - Vòng 2.
     */
    @Column(name = "waist", nullable = false)
    private Integer waist;

    /**
     * Số đo hông (cm) - Vòng 3.
     */
    @Column(name = "hips", nullable = false)
    private Integer hips;

    // =========================================================
    // Hồ sơ nghề nghiệp & thành tích
    // =========================================================

    /**
     * Nghề nghiệp hiện tại (ví dụ: "Người mẫu", "Diễn viên", "Doanh nhân").
     */
    @Column(name = "occupation", nullable = false, length = 100)
    private String occupation;

    /**
     * Trình độ học vấn (ví dụ: "Đại học", "Thạc sĩ").
     */
    @Column(name = "education", length = 100)
    private String education;

    /**
     * Danh hiệu và giải thưởng đã đạt được trước khi tham gia cuộc thi.
     */
    @Column(name = "achievements", columnDefinition = "TEXT")
    private String achievements;

    /**
     * Tiểu sử ngắn / Lời giới thiệu bản thân của ứng viên.
     * Dùng columnDefinition = "TEXT" để lưu văn bản dài.
     */
    @Column(name = "biography", columnDefinition = "TEXT")
    private String biography;

    /**
     * URL ảnh đại diện (avatar) của ứng viên.
     */
    @Column(name = "avatar_url")
    private String avatarUrl;

    // =========================================================
    // Thông tin thi đấu
    // =========================================================

    /**
     * Số báo danh trong cuộc thi (ví dụ: "NV-001").
     * Phải là duy nhất (unique) trong toàn bộ cuộc thi.
     */
    @Column(name = "contestant_number", nullable = false, unique = true, length = 20)
    private String contestantNumber;

    /**
     * Trạng thái thi đấu: ACTIVE (đang thi), ELIMINATED (bị loại), WINNER (đoạt giải).
     * Lưu dưới dạng String trong DB để dễ đọc.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private CandidateStatus status;

    // =========================================================
    // Audit Fields (tự động quản lý bởi JPA callbacks)
    // =========================================================

    /**
     * Thời điểm tạo hồ sơ — chỉ set một lần khi persist lần đầu.
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Thời điểm cập nhật hồ sơ lần cuối — tự động cập nhật mỗi khi entity thay đổi.
     */
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // =========================================================
    // JPA Lifecycle Callbacks
    // =========================================================

    /**
     * Tự động gán createdAt và updatedAt trước khi lưu lần đầu.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Tự động cập nhật updatedAt mỗi khi entity được update.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // =========================================================
    // Constructors
    // =========================================================

    public Candidate() {}

    public Candidate(Long id, String fullName, LocalDate dateOfBirth, String hometown,
                     String nationality, Double height, Double weight, Integer chest,
                     Integer waist, Integer hips, String occupation, String education,
                     String achievements, String biography, String avatarUrl,
                     String contestantNumber, CandidateStatus status) {
        this.id = id;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.hometown = hometown;
        this.nationality = nationality;
        this.height = height;
        this.weight = weight;
        this.chest = chest;
        this.waist = waist;
        this.hips = hips;
        this.occupation = occupation;
        this.education = education;
        this.achievements = achievements;
        this.biography = biography;
        this.avatarUrl = avatarUrl;
        this.contestantNumber = contestantNumber;
        this.status = status;
    }

    // =========================================================
    // Getters & Setters
    // =========================================================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getHometown() { return hometown; }
    public void setHometown(String hometown) { this.hometown = hometown; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public Double getHeight() { return height; }
    public void setHeight(Double height) { this.height = height; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public Integer getChest() { return chest; }
    public void setChest(Integer chest) { this.chest = chest; }

    public Integer getWaist() { return waist; }
    public void setWaist(Integer waist) { this.waist = waist; }

    public Integer getHips() { return hips; }
    public void setHips(Integer hips) { this.hips = hips; }

    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getAchievements() { return achievements; }
    public void setAchievements(String achievements) { this.achievements = achievements; }

    public String getBiography() { return biography; }
    public void setBiography(String biography) { this.biography = biography; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public String getContestantNumber() { return contestantNumber; }
    public void setContestantNumber(String contestantNumber) { this.contestantNumber = contestantNumber; }

    public CandidateStatus getStatus() { return status; }
    public void setStatus(CandidateStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
