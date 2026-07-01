package com.namvuong.candidate.service;

import com.namvuong.candidate.dto.CandidateRequestDTO;
import com.namvuong.candidate.dto.CandidateResponseDTO;

import java.util.List;

/**
 * Interface định nghĩa contract (hợp đồng) cho tầng Service của Candidate.
 *
 * Lợi ích của việc tách Interface:
 * - Dễ dàng thay thế implementation mà không ảnh hưởng tầng Controller
 * - Thuận tiện cho unit testing (mock interface)
 * - Tuân thủ nguyên tắc Dependency Inversion (SOLID)
 */
public interface CandidateService {

    /**
     * Lấy danh sách tất cả ứng viên.
     *
     * @return danh sách CandidateResponseDTO
     */
    List<CandidateResponseDTO> getAllCandidates();

    /**
     * Lấy thông tin ứng viên theo ID.
     *
     * @param id ID của ứng viên
     * @return CandidateResponseDTO nếu tìm thấy
     * @throws jakarta.persistence.EntityNotFoundException nếu không tìm thấy
     */
    CandidateResponseDTO getCandidateById(Long id);

    /**
     * Tạo mới hồ sơ ứng viên.
     *
     * @param requestDTO dữ liệu từ request body (đã qua validation)
     * @return CandidateResponseDTO của ứng viên vừa được tạo
     */
    CandidateResponseDTO createCandidate(CandidateRequestDTO requestDTO);

    /**
     * Cập nhật thông tin ứng viên theo ID.
     *
     * @param id         ID của ứng viên cần cập nhật
     * @param requestDTO dữ liệu mới từ request body (đã qua validation)
     * @return CandidateResponseDTO sau khi cập nhật
     * @throws jakarta.persistence.EntityNotFoundException nếu không tìm thấy
     */
    CandidateResponseDTO updateCandidate(Long id, CandidateRequestDTO requestDTO);

    /**
     * Xóa hồ sơ ứng viên theo ID.
     *
     * @param id ID của ứng viên cần xóa
     * @throws jakarta.persistence.EntityNotFoundException nếu không tìm thấy
     */
    void deleteCandidate(Long id);
}
