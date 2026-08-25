package com.example.mdc.controller;

import com.example.mdc.service.TestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class TestController {

    private final TestService testService;

    @GetMapping("/test")
    public String testEndpoint() {
        log.info("Nhận được yêu cầu từ Client tại Controller");
        testService.processBusinessLogic();
        log.info("Chuẩn bị trả về kết quả cho Client");
        return "Success";
    }
}
