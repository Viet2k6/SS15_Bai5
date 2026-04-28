package org.example.ss15_bai5.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_voucher")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserVoucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long voucherId;
    private LocalDateTime usedAt;

    public UserVoucher(Long userId, Long voucherId) {
        this.userId = userId;
        this.voucherId = voucherId;
        this.usedAt = LocalDateTime.now();
    }
}