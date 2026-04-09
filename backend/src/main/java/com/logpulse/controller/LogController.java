package com.logpulse.controller;

import com.logpulse.service.LogService;
import com.logpulse.model.LogEntry;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@RestController
@CrossOrigin
public class LogController {

    private final LogService service;

    public LogController(LogService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) throws Exception {
        service.processFile(file.getInputStream());
        return "Uploaded";
    }

    @PostMapping("/query")
    public List<LogEntry> query(@RequestBody Map<String, String> body) {
        return service.query(body.get("query"));
    }

    @GetMapping("/stats")
    public Map<String, Long> stats() {
        return service.getStats();
    }
}
