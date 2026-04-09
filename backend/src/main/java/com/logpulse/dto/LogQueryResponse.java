package com.logpulse.dto;

import com.logpulse.model.LogEntry;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class LogQueryResponse {
    private List<LogEntry> logs;
    private int totalPages;
    private long totalElements;
    private long executionTimeMs;
}
