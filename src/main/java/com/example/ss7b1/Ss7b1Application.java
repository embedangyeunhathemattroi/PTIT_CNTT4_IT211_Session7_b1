package com.example.ss7b1; 
import com.example.ss7b1.bank.digital.transaction.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Ss7b1Application {

    private TransactionService transactionService;

    public static void main(String[] args) {
        SpringApplication.run(Ss7b1Application.class, args);
    }

    @Bean
    public CommandLineRunner runTest(TransactionService transactionService) {
        this.transactionService = transactionService;
        return args -> {
            System.out.println("--- BẮT ĐẦU CHẠY THỬ NGHIỆM GIAO DỊCH ---");

            // Gọi hàm để ép Aspect phải chạy và in log
            transactionService.processPayment("VCB-123456789", 500000.0);

            System.out.println("--- KẾT THÚC THỬ NGHIỆM ---");
        };
    }
}
