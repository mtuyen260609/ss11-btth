package com.namvuong.candidate.controller;

import com.namvuong.candidate.dto.CandidateRequestDTO;
import com.namvuong.candidate.dto.CandidateResponseDTO;
import com.namvuong.candidate.service.CandidateService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller xử lý các HTTP request liên quan đến Candidate.
 *
 * Base URL: /api/candidates
 *
 * Trách nhiệm của tầng Controller:
 * - Nhận và parse HTTP Request
 * - Kích hoạt Bean Validation bằng @Valid
 * - Ủy thác xử lý nghiệp vụ cho CandidateService
 * - Đóng gói kết quả thành HTTP Response với status code phù hợp
 * - Xử lý các ngoại lệ và trả về thông báo lỗi có cấu trúc
 */
@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    /**
     * Constructor Injection — inject CandidateService vào Controller.
     */
    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    // =========================================================
    // 1. GET ALL — Lấy danh sách tất cả ứng viên
    // =========================================================

    /**
     * GET /api/candidates
     *
     * Lấy danh sách toàn bộ ứng viên trong hệ thống.
     *
     * @return 200 OK + List<CandidateResponseDTO>
     */
    @GetMapping
    public ResponseEntity<List<CandidateResponseDTO>> getAllCandidates() {
        List<CandidateResponseDTO> candidates = candidateService.getAllCandidates();
        return ResponseEntity.ok(candidates);
    }

    // =========================================================
    // 2. GET BY ID — Lấy ứng viên theo ID
    // =========================================================

    /**
     * GET /api/candidates/{id}
     *
     * Lấy thông tin chi tiết của một ứng viên theo ID.
     *
     * @param id ID của ứng viên (path variable)
     * @return 200 OK + CandidateResponseDTO | 404 Not Found nếu không tồn tại
     */
    @GetMapping("/{id}")
    public ResponseEntity<CandidateResponseDTO> getCandidateById(@PathVariable Long id) {
        CandidateResponseDTO candidate = candidateService.getCandidateById(id);
        return ResponseEntity.ok(candidate);
    }

    // =========================================================
    // 3. CREATE — Tạo mới ứng viên
    // =========================================================

    /**
     * POST /api/candidates
     *
     * Tạo mới hồ sơ ứng viên.
     * @Valid kích hoạt Bean Validation trên CandidateRequestDTO.
     *
     * @param requestDTO dữ liệu ứng viên từ request body
     * @return 201 Created + CandidateResponseDTO của ứng viên vừa tạo
     */
    @PostMapping
    public ResponseEntity<CandidateResponseDTO> createCandidate(
            @Valid @RequestBody CandidateRequestDTO requestDTO) {
        CandidateResponseDTO createdCandidate = candidateService.createCandidate(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCandidate);
    }

    // =========================================================
    // 4. UPDATE — Cập nhật ứng viên
    // =========================================================

    /**
     * PUT /api/candidates/{id}
     *
     * Cập nhật toàn bộ thông tin của ứng viên theo ID.
     * Sử dụng PUT (thay thế hoàn toàn) thay vì PATCH (cập nhật một phần).
     *
     * @param id         ID của ứng viên cần cập nhật (path variable)
     * @param requestDTO dữ liệu mới từ request body
     * @return 200 OK + CandidateResponseDTO sau khi cập nhật | 404 Not Found
     */
    @PutMapping("/{id}")
    public ResponseEntity<CandidateResponseDTO> updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody CandidateRequestDTO requestDTO) {
        CandidateResponseDTO updatedCandidate = candidateService.updateCandidate(id, requestDTO);
        return ResponseEntity.ok(updatedCandidate);
    }

    // =========================================================
    // 5. DELETE — Xóa ứng viên
    // =========================================================

    /**
     * DELETE /api/candidates/{id}
     *
     * Xóa hồ sơ ứng viên theo ID.
     *
     * @param id ID của ứng viên cần xóa (path variable)
     * @return 204 No Content nếu xóa thành công | 404 Not Found nếu không tồn tại
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }

    // =========================================================
    // Exception Handlers — Xử lý ngoại lệ tập trung
    // =========================================================

    /**
     * Xử lý lỗi 404 Not Found khi không tìm thấy ứng viên theo ID.
     * Được ném từ Service khi gọi findById() thất bại.
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleEntityNotFound(EntityNotFoundException ex) {
        Map<String, String> errorBody = new HashMap<>();
        errorBody.put("error", "Not Found");
        errorBody.put("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorBody);
    }

    /**
     * Xử lý lỗi 400 Bad Request khi vi phạm business logic
     * (ví dụ: số báo danh bị trùng lặp).
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        Map<String, String> errorBody = new HashMap<>();
        errorBody.put("error", "Bad Request");
        errorBody.put("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBody);
    }

    /**
     * Xử lý lỗi 400 Bad Request khi Bean Validation thất bại (@Valid).
     * Trả về map chứa tên field và thông báo lỗi tương ứng.
     *
     * Ví dụ response:
     * {
     *   "fullName": "Họ và tên không được để trống",
     *   "height": "Chiều cao tối thiểu là 140 cm"
     * }
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
