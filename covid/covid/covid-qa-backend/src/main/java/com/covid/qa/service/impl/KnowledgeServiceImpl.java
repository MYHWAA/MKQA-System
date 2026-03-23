package com.covid.qa.service.impl;

import com.covid.qa.model.Knowledge;
import com.covid.qa.repository.KnowledgeRepository;
import com.covid.qa.service.KnowledgeService;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class KnowledgeServiceImpl implements KnowledgeService {
    
    @Autowired
    private KnowledgeRepository knowledgeRepository;
    
    @Override
    public Knowledge addKnowledge(Knowledge knowledge) {
        knowledge.setCreateTime(LocalDateTime.now());
        knowledge.setUpdateTime(LocalDateTime.now());
        return knowledgeRepository.save(knowledge);
    }
    
    @Override
    public Knowledge updateKnowledge(Knowledge knowledge) {
        knowledge.setUpdateTime(LocalDateTime.now());
        return knowledgeRepository.save(knowledge);
    }
    
    @Override
    public void deleteKnowledge(Long id) {
        knowledgeRepository.deleteById(id);
    }
    
    @Override
    public Knowledge getKnowledgeById(Long id) {
        return knowledgeRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<Knowledge> getAllKnowledge() {
        return knowledgeRepository.findAll();
    }
    
    @Override
    public List<Knowledge> searchKnowledge(String keyword) {
        return knowledgeRepository.findByQuestionContaining(keyword);
    }
    
    @Override
    public void crawlAndAddKnowledge() throws Exception {
        // 示例：从某个健康网站爬取相关知识
        String url = "https://example.com/covid-info"; // 实际使用时替换为真实URL
        Document doc = Jsoup.connect(url).get();
        
        // 解析网页内容，提取问题和答案（选择器需要根据实际网页结构调整）
        Elements items = doc.select(".knowledge-item");
        for (Element item : items) {
            Knowledge knowledge = new Knowledge();
            knowledge.setQuestion(item.select(".question").text());
            knowledge.setAnswer(item.select(".answer").text());
            knowledge.setCategory("covid-19");
            knowledge.setCreateTime(LocalDateTime.now());
            knowledge.setUpdateTime(LocalDateTime.now());
            
            // 避免重复添加
            List<Knowledge> existing = knowledgeRepository.findByQuestionContaining(knowledge.getQuestion());
            if (existing.isEmpty()) {
                knowledgeRepository.save(knowledge);
            }
        }
    }
}
