package com.example.mdc.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TestService {

    public void processBusinessLogic() {
        log.info("Bắt đầu xử lý logic nghiệp vụ trong Service...");
        
        try {
            // Giả lập xử lý nghiệp vụ
            Thread.sleep(500);
            log.info("Đang tính toán dữ liệu nội bộ...");
        } catch (InterruptedException e) {
            log.error("Lỗi khi xử lý", e);
            Thread.currentThread().interrupt();
        }
        
        log.info("Hoàn thành xử lý nghiệp vụ");
    }
}
