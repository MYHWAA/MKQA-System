package com.covid.qa.controller;

import com.covid.qa.service.QAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/qa")
@CrossOrigin(origins = "*") // 允许跨域访问
public class QAController {
    
    @Autowired
    private QAService qaService;
    
    @PostMapping("/ask")
    public ResponseEntity<String> askQuestion(@RequestBody String question) {
        if (question == null || question.trim().isEmpty()) {
            return new ResponseEntity<>("请输入您的问题", HttpStatus.BAD_REQUEST);
        }
        
        String answer = qaService.getAnswer(question);
        return new ResponseEntity<>(answer, HttpStatus.OK);
    }
}
