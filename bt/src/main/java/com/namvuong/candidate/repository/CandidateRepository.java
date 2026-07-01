package com.namvuong.candidate.repository;

import com.namvuong.candidate.entity.Candidate;
import com.namvuong.candidate.entity.CandidateStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository cho Entity Candidate.
 *
 * Kế thừa JpaRepository để tự động có các phương thức CRUD cơ bản:
 * - findAll(), findById(), save(), deleteById(), existsById(), count(), ...
 *
 * Ngoài ra định nghĩa thêm các phương thức query tùy chỉnh theo quy ước
 * đặt tên của Spring Data JPA (Derived Query Methods).
 */
@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    /**
     * Kiểm tra xem số báo danh đã tồn tại trong hệ thống chưa.
     * Dùng để validate trước khi tạo mới hoặc cập nhật ứng viên.
     *
     * @param contestantNumber số báo danh cần kiểm tra
     * @return true nếu số báo danh đã tồn tại
     */
    boolean existsByContestantNumber(String contestantNumber);

    /**
     * Kiểm tra số báo danh đã tồn tại nhưng KHÔNG thuộc về ứng viên có ID cho trước.
     * Dùng trong thao tác PUT để tránh conflict khi ứng viên giữ nguyên số báo danh của mình.
     *
     * @param contestantNumber số báo danh cần kiểm tra
     * @param id               ID của ứng viên cần loại trừ
     * @return true nếu số báo danh đã được dùng bởi ứng viên khác
     */
    boolean existsByContestantNumberAndIdNot(String contestantNumber, Long id);

    /**
     * Tìm ứng viên theo số báo danh.
     *
     * @param contestantNumber số báo danh
     * @return Optional chứa ứng viên nếu tìm thấy
     */
    Optional<Candidate> findByContestantNumber(String contestantNumber);

    /**
     * Lấy danh sách ứng viên theo trạng thái thi đấu.
     *
     * @param status trạng thái (ACTIVE, ELIMINATED, WINNER)
     * @return danh sách ứng viên phù hợp
     */
    List<Candidate> findByStatus(CandidateStatus status);

    /**
     * Tìm kiếm ứng viên theo tên (không phân biệt hoa thường, tìm kiếm gần đúng).
     *
     * @param fullName tên cần tìm
     * @return danh sách ứng viên có tên khớp
     */
    List<Candidate> findByFullNameContainingIgnoreCase(String fullName);
}
