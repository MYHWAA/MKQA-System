package com.covid.qa.service.impl;

import com.covid.qa.model.Knowledge;
import com.covid.qa.service.KnowledgeService;
import com.covid.qa.service.QAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QAServiceImpl implements QAService {
    
    @Autowired
    private KnowledgeService knowledgeService;
    
    @Override
    public String getAnswer(String question) {
        // 1. 预处理问题：去除标点符号，转为小写等
        String processedQuestion = preprocessQuestion(question);
        
        // 2. 在知识库中搜索相关问题
        List<Knowledge> matches = knowledgeService.searchKnowledge(processedQuestion);
        
        // 3. 找到最匹配的答案返回
        if (!matches.isEmpty()) {
            // 简单策略：返回第一个匹配的答案
            return matches.get(0).getAnswer();
        } else {
            // 如果没有找到匹配的答案，返回默认回复
            return "抱歉，我暂时无法回答这个问题。请尝试其他问题，或者查阅相关权威资料。";
        }
    }
    
    private String preprocessQuestion(String question) {
        // 简单的预处理：去除标点，转为小写
        return question.replaceAll("[^a-zA-Z0-9\u4e00-\u9fa5]", "")
                       .toLowerCase();
    }
}
