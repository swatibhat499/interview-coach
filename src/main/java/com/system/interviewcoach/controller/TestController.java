package com.system.interviewcoach.controller;

import com.system.interviewcoach.service.GeminiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestController {

    private final GeminiService geminiService;

    public TestController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/gemini")
    public String testGemini(
            @RequestParam String sessionId,
            @RequestParam String message) {
        return geminiService.chat(sessionId, message);
    }

    @DeleteMapping("/session/{sessionId}")
    public String clearSession(
            @PathVariable String sessionId) {
        geminiService.clearSession(sessionId);
        return "Session cleared: " + sessionId;
    }
}