package com.logpulse.engine;

import com.logpulse.model.LogEntry;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class IndexingEngine {

    private final Map<String, List<LogEntry>> index = new ConcurrentHashMap<>();

    public void indexLogs(List<LogEntry> logs) {
        for (LogEntry log : logs) {

            index.computeIfAbsent(log.getLevel(), k -> new ArrayList<>()).add(log);

            for (String word : log.getMessage().split(" ")) {
                index.computeIfAbsent(word.toLowerCase(), k -> new ArrayList<>()).add(log);
            }
        }
    }

    public List<LogEntry> search(String query) {
        return index.getOrDefault(query.toLowerCase(), Collections.emptyList());
    }
}
