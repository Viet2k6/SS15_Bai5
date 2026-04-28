package org.example.ss15_bai5.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.ss15_bai5.model.UserVoucher;
import org.example.ss15_bai5.model.Voucher;
import org.example.ss15_bai5.repository.UserVoucherRepository;
import org.example.ss15_bai5.repository.VoucherRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VoucherService {

    private final VoucherRepository voucherRepository;
    private final UserVoucherRepository userVoucherRepository;

    @Transactional
    public String applyVoucher(Long userId, String code) {
        Voucher voucher = voucherRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Voucher không tồn tại"));


        if (!voucher.getStatus().equals("ACTIVE")) {
            throw new RuntimeException("Voucher đã bị vô hiệu hóa");
        }

        if (voucher.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Voucher đã hết hạn");
        }

        if (voucher.getQuantity() <= 0) {
            throw new RuntimeException("Voucher đã hết lượt sử dụng");
        }

        if (userVoucherRepository.existsByUserIdAndVoucherId(userId, voucher.getId())) {
            throw new RuntimeException("Bạn đã sử dụng voucher này rồi");
        }

        voucher.setQuantity(voucher.getQuantity() - 1);
        userVoucherRepository.save(new UserVoucher(userId, voucher.getId()));
        return "Áp dụng voucher thành công!";
    }
}