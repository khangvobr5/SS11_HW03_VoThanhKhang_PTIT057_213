package com.example.mdc.filter;

import io.opentelemetry.api.trace.Span;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class TraceMdcFilter extends OncePerRequestFilter {

    private static final String TRACE_ID_KEY = "trace_id";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        // Trích xuất traceId từ OpenTelemetry
        String traceId = Span.current().getSpanContext().getTraceId();
        
        // OpenTelemetry trả về traceId toàn số 0 nếu không có trace hiện hành. 
        // Trong thực tế, có thể sử dụng traceId do header truyền vào hoặc tạo mới nếu cần.
        // Để minh chứng hoạt động, ta có thể sinh traceId ngẫu nhiên nếu nó rỗng hoặc toàn 0.
        if (traceId == null || traceId.equals("00000000000000000000000000000000")) {
            traceId = java.util.UUID.randomUUID().toString().replace("-", "");
        }

        try {
            // Nạp traceId vào SLF4J MDC
            MDC.put(TRACE_ID_KEY, traceId);
            
            log.info("Bắt đầu xử lý request tới URI: {}", request.getRequestURI());
            
            filterChain.doFilter(request, response);
            
            log.info("Hoàn thành xử lý request tới URI: {}", request.getRequestURI());
        } finally {
            // Cơ chế an toàn: Xóa MDC để ngăn ngừa rò rỉ bộ nhớ / nhiễm chéo thread
            MDC.clear(); // hoặc MDC.remove(TRACE_ID_KEY);
        }
    }
}
