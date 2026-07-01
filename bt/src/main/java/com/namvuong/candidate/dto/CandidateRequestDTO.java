package com.namvuong.candidate.dto;

import com.namvuong.candidate.entity.CandidateStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

/**
 * DTO dùng cho request body của các thao tác TẠO MỚI (POST) và CẬP NHẬT (PUT) ứng viên.
 *
 * Tích hợp JSR-303 / Jakarta Bean Validation để đảm bảo tính toàn vẹn dữ liệu
 * trước khi xử lý ở tầng Service.
 */
public class CandidateRequestDTO {

    // =========================================================
    // Thông tin cá nhân
    // =========================================================

    /**
     * Họ tên đầy đủ — bắt buộc, tối đa 100 ký tự.
     */
    @NotBlank(message = "Họ và tên không được để trống")
    @Size(min = 2, max = 100, message = "Họ và tên phải từ 2 đến 100 ký tự")
    private String fullName;

    /**
     * Ngày sinh — bắt buộc, phải là ngày trong quá khứ.
     */
    @NotNull(message = "Ngày sinh không được để trống")
    @Past(message = "Ngày sinh phải là ngày trong quá khứ")
    private LocalDate dateOfBirth;

    /**
     * Quê quán — bắt buộc.
     */
    @NotBlank(message = "Quê quán không được để trống")
    @Size(max = 100, message = "Quê quán tối đa 100 ký tự")
    private String hometown;

    /**
     * Quốc tịch — bắt buộc.
     */
    @NotBlank(message = "Quốc tịch không được để trống")
    @Size(max = 50, message = "Quốc tịch tối đa 50 ký tự")
    private String nationality;

    // =========================================================
    // Thông số hình thể
    // =========================================================

    /**
     * Chiều cao (cm) — bắt buộc, hợp lệ trong khoảng 140–220 cm.
     */
    @NotNull(message = "Chiều cao không được để trống")
    @DecimalMin(value = "140.0", message = "Chiều cao tối thiểu là 140 cm")
    @DecimalMax(value = "220.0", message = "Chiều cao tối đa là 220 cm")
    private Double height;

    /**
     * Cân nặng (kg) — bắt buộc, hợp lệ trong khoảng 40–150 kg.
     */
    @NotNull(message = "Cân nặng không được để trống")
    @DecimalMin(value = "40.0", message = "Cân nặng tối thiểu là 40 kg")
    @DecimalMax(value = "150.0", message = "Cân nặng tối đa là 150 kg")
    private Double weight;

    /**
     * Số đo ngực (cm) — bắt buộc, hợp lệ trong khoảng 60–140 cm.
     */
    @NotNull(message = "Số đo ngực không được để trống")
    @Min(value = 60, message = "Số đo ngực tối thiểu là 60 cm")
    @Max(value = 140, message = "Số đo ngực tối đa là 140 cm")
    private Integer chest;

    /**
     * Số đo eo (cm) — bắt buộc, hợp lệ trong khoảng 55–120 cm.
     */
    @NotNull(message = "Số đo eo không được để trống")
    @Min(value = 55, message = "Số đo eo tối thiểu là 55 cm")
    @Max(value = 120, message = "Số đo eo tối đa là 120 cm")
    private Integer waist;

    /**
     * Số đo hông (cm) — bắt buộc, hợp lệ trong khoảng 60–130 cm.
     */
    @NotNull(message = "Số đo hông không được để trống")
    @Min(value = 60, message = "Số đo hông tối thiểu là 60 cm")
    @Max(value = 130, message = "Số đo hông tối đa là 130 cm")
    private Integer hips;

    // =========================================================
    // Hồ sơ nghề nghiệp
    // =========================================================

    /**
     * Nghề nghiệp — bắt buộc, tối đa 100 ký tự.
     */
    @NotBlank(message = "Nghề nghiệp không được để trống")
    @Size(max = 100, message = "Nghề nghiệp tối đa 100 ký tự")
    private String occupation;

    /**
     * Trình độ học vấn — không bắt buộc, tối đa 100 ký tự.
     */
    @Size(max = 100, message = "Trình độ học vấn tối đa 100 ký tự")
    private String education;

    /**
     * Thành tích / Danh hiệu — không bắt buộc.
     */
    private String achievements;

    /**
     * Tiểu sử / Giới thiệu — không bắt buộc, tối đa 2000 ký tự.
     */
    @Size(max = 2000, message = "Tiểu sử tối đa 2000 ký tự")
    private String biography;

    /**
     * URL ảnh đại diện — không bắt buộc, phải là URL hợp lệ nếu cung cấp.
     */
    @Size(max = 500, message = "URL ảnh tối đa 500 ký tự")
    private String avatarUrl;

    // =========================================================
    // Thông tin thi đấu
    // =========================================================

    /**
     * Số báo danh — bắt buộc, tối đa 20 ký tự (ví dụ: "NV-001").
     */
    @NotBlank(message = "Số báo danh không được để trống")
    @Size(max = 20, message = "Số báo danh tối đa 20 ký tự")
    private String contestantNumber;

    /**
     * Trạng thái thi đấu — bắt buộc.
     */
    @NotNull(message = "Trạng thái không được để trống")
    private CandidateStatus status;

    // =========================================================
    // Constructors
    // =========================================================

    public CandidateRequestDTO() {}

    public CandidateRequestDTO(String fullName, LocalDate dateOfBirth, String hometown,
                                String nationality, Double height, Double weight,
                                Integer chest, Integer waist, Integer hips,
                                String occupation, String education, String achievements,
                                String biography, String avatarUrl,
                                String contestantNumber, CandidateStatus status) {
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
}
