package com.namvuong.candidate.dto;

import com.namvuong.candidate.entity.CandidateStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

/**
 * DTO dùng để TRẢ VỀ dữ liệu ứng viên trong các HTTP Response.
 *
 * Lý do tách khỏi RequestDTO:
 * - Bao gồm các trường chỉ đọc: id, createdAt, updatedAt, age (tính từ dateOfBirth)
 * - Kiểm soát chính xác dữ liệu nào được expose ra ngoài API
 * - Tuân thủ nguyên tắc phân tách trách nhiệm (Separation of Concerns)
 */
public class CandidateResponseDTO {

    // =========================================================
    // Thông tin hệ thống (chỉ đọc)
    // =========================================================

    private Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // =========================================================
    // Thông tin cá nhân
    // =========================================================

    private String fullName;
    private LocalDate dateOfBirth;

    /**
     * Tuổi được tính động từ dateOfBirth — không lưu trong DB,
     * chỉ tính khi tạo DTO để tránh dữ liệu lỗi thời.
     */
    private Integer age;

    private String hometown;
    private String nationality;

    // =========================================================
    // Thông số hình thể
    // =========================================================

    private Double height;
    private Double weight;
    private Integer chest;
    private Integer waist;
    private Integer hips;

    // =========================================================
    // Hồ sơ nghề nghiệp
    // =========================================================

    private String occupation;
    private String education;
    private String achievements;
    private String biography;
    private String avatarUrl;

    // =========================================================
    // Thông tin thi đấu
    // =========================================================

    private String contestantNumber;
    private CandidateStatus status;

    // =========================================================
    // Constructors
    // =========================================================

    public CandidateResponseDTO() {}

    public CandidateResponseDTO(Long id, String fullName, LocalDate dateOfBirth,
                                 String hometown, String nationality,
                                 Double height, Double weight,
                                 Integer chest, Integer waist, Integer hips,
                                 String occupation, String education,
                                 String achievements, String biography,
                                 String avatarUrl, String contestantNumber,
                                 CandidateStatus status,
                                 LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        // Tính tuổi tự động từ ngày sinh
        this.age = (dateOfBirth != null) ? Period.between(dateOfBirth, LocalDate.now()).getYears() : null;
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
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // =========================================================
    // Getters & Setters
    // =========================================================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
        this.age = (dateOfBirth != null) ? Period.between(dateOfBirth, LocalDate.now()).getYears() : null;
    }

    public Integer getAge() { return age; }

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
