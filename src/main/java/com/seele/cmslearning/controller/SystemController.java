package com.seele.cmslearning.controller;

import com.seele.cmslearning.mapper.SystemMapper;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system")
@RequiredArgsConstructor
public class SystemController {

    private final SystemMapper systemMapper;

    @GetMapping("/health")
    public SystemStatus health() {
        return new SystemStatus("cms-learning", systemMapper.currentDatabase(), Instant.now());
    }

    public record SystemStatus(String service, String database, Instant checkedAt) {
    }
}
