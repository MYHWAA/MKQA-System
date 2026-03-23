package com.covid.qa.controller;

import com.covid.qa.model.Knowledge;
import com.covid.qa.service.KnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge")
@CrossOrigin(origins = "*") // 允许跨域访问
public class KnowledgeController {
    
    @Autowired
    private KnowledgeService knowledgeService;
    
    @PostMapping
    public ResponseEntity<Knowledge> addKnowledge(@RequestBody Knowledge knowledge) {
        return new ResponseEntity<>(knowledgeService.addKnowledge(knowledge), HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Knowledge> updateKnowledge(@PathVariable Long id, @RequestBody Knowledge knowledge) {
        knowledge.setId(id);
        return new ResponseEntity<>(knowledgeService.updateKnowledge(knowledge), HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteKnowledge(@PathVariable Long id) {
        knowledgeService.deleteKnowledge(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Knowledge> getKnowledgeById(@PathVariable Long id) {
        Knowledge knowledge = knowledgeService.getKnowledgeById(id);
        return knowledge != null ? 
               new ResponseEntity<>(knowledge, HttpStatus.OK) : 
               new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @GetMapping
    public ResponseEntity<List<Knowledge>> getAllKnowledge() {
        return new ResponseEntity<>(knowledgeService.getAllKnowledge(), HttpStatus.OK);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Knowledge>> searchKnowledge(@RequestParam String keyword) {
        return new ResponseEntity<>(knowledgeService.searchKnowledge(keyword), HttpStatus.OK);
    }
    
    @PostMapping("/crawl")
    public ResponseEntity<Void> crawlAndAddKnowledge() {
        try {
            knowledgeService.crawlAndAddKnowledge();
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
