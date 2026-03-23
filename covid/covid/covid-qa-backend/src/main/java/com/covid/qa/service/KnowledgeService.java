package com.covid.qa.service;

import com.covid.qa.model.Knowledge;
import java.util.List;

public interface KnowledgeService {
    // 添加知识
    Knowledge addKnowledge(Knowledge knowledge);
    
    // 更新知识
    Knowledge updateKnowledge(Knowledge knowledge);
    
    // 删除知识
    void deleteKnowledge(Long id);
    
    // 根据ID查询知识
    Knowledge getKnowledgeById(Long id);
    
    // 查询所有知识
    List<Knowledge> getAllKnowledge();
    
    // 根据关键词搜索相关知识
    List<Knowledge> searchKnowledge(String keyword);
    
    // 从网络爬取知识并添加到知识库
    void crawlAndAddKnowledge() throws Exception;
}
