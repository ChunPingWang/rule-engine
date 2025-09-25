package com.example.rule.domain.service;

import com.example.rule.domain.model.Criteria;

/**
 * 條件命令介面
 * 定義條件評估的基本合約
 */
@FunctionalInterface
public interface CriteriaCommand {
    
    /**
     * 執行條件評估
     * @param criteria 包含評估所需資料的條件物件
     * @return true 如果條件符合，false 如果條件不符合
     */
    boolean execute(Criteria criteria);
}