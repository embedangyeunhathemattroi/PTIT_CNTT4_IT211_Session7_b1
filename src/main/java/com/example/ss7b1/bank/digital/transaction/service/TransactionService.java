package com.example.ss7b1.bank.digital.transaction.service;

import org.springframework.stereotype.Service; // Thêm import này

@Service // BẮT BUỘC PHẢI CÓ: Để Spring nhận diện và tạo Bean
public class TransactionService {

    public boolean processPayment(String accountNumber, double amount) {
        System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản " + accountNumber);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }
}
