package com.telstraacademy.portfolioalerts.websocket;


import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class WebSocketSessionManager {

    private final Set<String> sessions = ConcurrentHashMap.newKeySet();

    public void add(String sessionId) {
        sessions.add(sessionId);
    }

    public void remove(String sessionId) {
        sessions.remove(sessionId);
    }

    public int getActiveSessions() {
        return sessions.size();
    }
}

