package org.example.ss15_bai5.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss15_bai5.service.VoucherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class VoucherController {

    private final VoucherService voucherService;
    @PostMapping("/apply-voucher")
    public String applyVoucher(@RequestParam String code, Model model) {
        Long userId = 1L;
        try {
            String message = voucherService.applyVoucher(userId, code);
            model.addAttribute("success", message);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "cart";
    }
}
