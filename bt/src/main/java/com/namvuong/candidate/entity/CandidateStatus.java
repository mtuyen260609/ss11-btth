package com.namvuong.candidate.entity;

/**
 * Enum đại diện cho trạng thái thi đấu của ứng viên trong cuộc thi Nam Vương.
 *
 * ACTIVE     - Đang tham gia thi đấu
 * ELIMINATED - Đã bị loại
 * WINNER     - Đoạt giải / Nhà vô địch
 */
public enum CandidateStatus {
    ACTIVE,
    ELIMINATED,
    WINNER
}
