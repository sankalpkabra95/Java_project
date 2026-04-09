package com.logpulse.service;

import com.logpulse.model.LogEntry;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LogStore {

    private final List<LogEntry> logs = new ArrayList<>();

    public void add(LogEntry log) {
        logs.add(log);
    }

    public List<LogEntry> getAll() {
        return logs;
    }
}
