package com.namvuong.candidate.service.impl;

import com.namvuong.candidate.dto.CandidateRequestDTO;
import com.namvuong.candidate.dto.CandidateResponseDTO;
import com.namvuong.candidate.entity.Candidate;
import com.namvuong.candidate.repository.CandidateRepository;
import com.namvuong.candidate.service.CandidateService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Triển khai (Implementation) của CandidateService.
 *
 * Tầng này chịu trách nhiệm:
 * 1. Business Logic: validate dữ liệu nghiệp vụ (ví dụ: check số báo danh trùng lặp)
 * 2. Mapping: chuyển đổi giữa Entity ↔ DTO
 * 3. Gọi Repository để thao tác với database
 * 4. Xử lý ngoại lệ nghiệp vụ
 */
@Service
@Transactional
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    /**
     * Constructor Injection — được khuyến nghị hơn Field Injection vì:
     * - Dễ kiểm thử (có thể inject mock dễ dàng)
     * - Đảm bảo dependency không null khi tạo bean
     */
    public CandidateServiceImpl(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    // =========================================================
    // 1. GET ALL — Lấy danh sách tất cả ứng viên
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<CandidateResponseDTO> getAllCandidates() {
        return candidateRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // =========================================================
    // 2. GET BY ID — Lấy ứng viên theo ID
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public CandidateResponseDTO getCandidateById(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Không tìm thấy ứng viên với ID: " + id
                ));
        return mapToResponseDTO(candidate);
    }

    // =========================================================
    // 3. CREATE — Tạo mới ứng viên
    // =========================================================

    @Override
    public CandidateResponseDTO createCandidate(CandidateRequestDTO requestDTO) {
        // Business validation: kiểm tra số báo danh đã tồn tại chưa
        if (candidateRepository.existsByContestantNumber(requestDTO.getContestantNumber())) {
            throw new IllegalArgumentException(
                    "Số báo danh '" + requestDTO.getContestantNumber() + "' đã được sử dụng bởi ứng viên khác"
            );
        }

        Candidate candidate = mapToEntity(requestDTO);
        Candidate savedCandidate = candidateRepository.save(candidate);
        return mapToResponseDTO(savedCandidate);
    }

    // =========================================================
    // 4. UPDATE — Cập nhật thông tin ứng viên
    // =========================================================

    @Override
    public CandidateResponseDTO updateCandidate(Long id, CandidateRequestDTO requestDTO) {
        // Kiểm tra ứng viên tồn tại
        Candidate existingCandidate = candidateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Không tìm thấy ứng viên với ID: " + id
                ));

        // Business validation: kiểm tra số báo danh có bị trùng với ứng viên KHÁC không
        if (candidateRepository.existsByContestantNumberAndIdNot(requestDTO.getContestantNumber(), id)) {
            throw new IllegalArgumentException(
                    "Số báo danh '" + requestDTO.getContestantNumber() + "' đã được sử dụng bởi ứng viên khác"
            );
        }

        // Cập nhật từng field từ requestDTO vào entity hiện có
        updateEntityFromDTO(existingCandidate, requestDTO);

        Candidate updatedCandidate = candidateRepository.save(existingCandidate);
        return mapToResponseDTO(updatedCandidate);
    }

    // =========================================================
    // 5. DELETE — Xóa ứng viên
    // =========================================================

    @Override
    public void deleteCandidate(Long id) {
        // Kiểm tra tồn tại trước khi xóa để trả về lỗi có nghĩa
        if (!candidateRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Không tìm thấy ứng viên với ID: " + id
            );
        }
        candidateRepository.deleteById(id);
    }

    // =========================================================
    // Private Helper Methods — Mapping
    // =========================================================

    /**
     * Chuyển đổi từ RequestDTO → Entity (dùng khi tạo mới).
     * Không set id, createdAt, updatedAt — các field đó do JPA tự quản lý.
     */
    private Candidate mapToEntity(CandidateRequestDTO dto) {
        Candidate candidate = new Candidate();
        candidate.setFullName(dto.getFullName());
        candidate.setDateOfBirth(dto.getDateOfBirth());
        candidate.setHometown(dto.getHometown());
        candidate.setNationality(dto.getNationality());
        candidate.setHeight(dto.getHeight());
        candidate.setWeight(dto.getWeight());
        candidate.setChest(dto.getChest());
        candidate.setWaist(dto.getWaist());
        candidate.setHips(dto.getHips());
        candidate.setOccupation(dto.getOccupation());
        candidate.setEducation(dto.getEducation());
        candidate.setAchievements(dto.getAchievements());
        candidate.setBiography(dto.getBiography());
        candidate.setAvatarUrl(dto.getAvatarUrl());
        candidate.setContestantNumber(dto.getContestantNumber());
        candidate.setStatus(dto.getStatus());
        return candidate;
    }

    /**
     * Cập nhật một Entity đang tồn tại từ RequestDTO (dùng khi cập nhật).
     * Giữ nguyên id, createdAt của entity gốc.
     */
    private void updateEntityFromDTO(Candidate candidate, CandidateRequestDTO dto) {
        candidate.setFullName(dto.getFullName());
        candidate.setDateOfBirth(dto.getDateOfBirth());
        candidate.setHometown(dto.getHometown());
        candidate.setNationality(dto.getNationality());
        candidate.setHeight(dto.getHeight());
        candidate.setWeight(dto.getWeight());
        candidate.setChest(dto.getChest());
        candidate.setWaist(dto.getWaist());
        candidate.setHips(dto.getHips());
        candidate.setOccupation(dto.getOccupation());
        candidate.setEducation(dto.getEducation());
        candidate.setAchievements(dto.getAchievements());
        candidate.setBiography(dto.getBiography());
        candidate.setAvatarUrl(dto.getAvatarUrl());
        candidate.setContestantNumber(dto.getContestantNumber());
        candidate.setStatus(dto.getStatus());
        // updatedAt sẽ tự động cập nhật qua @PreUpdate trong Entity
    }

    /**
     * Chuyển đổi từ Entity → ResponseDTO (dùng để trả về client).
     */
    private CandidateResponseDTO mapToResponseDTO(Candidate candidate) {
        return new CandidateResponseDTO(
                candidate.getId(),
                candidate.getFullName(),
                candidate.getDateOfBirth(),
                candidate.getHometown(),
                candidate.getNationality(),
                candidate.getHeight(),
                candidate.getWeight(),
                candidate.getChest(),
                candidate.getWaist(),
                candidate.getHips(),
                candidate.getOccupation(),
                candidate.getEducation(),
                candidate.getAchievements(),
                candidate.getBiography(),
                candidate.getAvatarUrl(),
                candidate.getContestantNumber(),
                candidate.getStatus(),
                candidate.getCreatedAt(),
                candidate.getUpdatedAt()
        );
    }
}
