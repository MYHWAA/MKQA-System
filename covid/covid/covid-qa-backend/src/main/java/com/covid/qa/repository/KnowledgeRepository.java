package com.covid.qa.repository;

import com.covid.qa.model.Knowledge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KnowledgeRepository extends JpaRepository<Knowledge, Long> {
    
    // 模糊查询匹配问题
    @Query("SELECT k FROM Knowledge k WHERE k.question LIKE %:keyword%")
    List<Knowledge> findByQuestionContaining(@Param("keyword") String keyword);
    
    // 根据分类查询
    List<Knowledge> findByCategory(String category);
}
