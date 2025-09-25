package com.example.rule.domain.service.rule;

import java.time.LocalDate;
import com.example.rule.domain.model.Criteria;
import com.example.rule.domain.service.CriteriaCommand;

/**
 * 給付起始日條件檢核
 * 實作 CriteriaCommand 介面以評估給付起始日相關的業務規則
 */
public class BenefitStartDateRule implements CriteriaCommand {
    
    private static final String BENEFIT_START_DATE_KEY = "benefitStartDate";
    private static final String CURRENT_DATE_KEY = "currentDate";

    @Override
    public boolean execute(Criteria criteria) {
        // 檢查必要的屬性是否存在
        if (!criteria.hasAttribute(BENEFIT_START_DATE_KEY) || 
            !criteria.hasAttribute(CURRENT_DATE_KEY)) {
            return false;
        }

        // 取得給付起始日和當前日期
        LocalDate benefitStartDate = criteria.getDateAttribute(BENEFIT_START_DATE_KEY)
            .orElseThrow(() -> new IllegalArgumentException("Benefit start date is required"));
        if (benefitStartDate == null) {
            throw new IllegalArgumentException("Benefit start date is required");
        }
            
        LocalDate currentDate = criteria.getDateAttribute(CURRENT_DATE_KEY)
            .orElseThrow(() -> new IllegalArgumentException("Current date is required"));
        if (currentDate == null) {
            throw new IllegalArgumentException("Current date is required");
        }

        // 檢核給付起始日是否合法（不能早於當前日期）
        return !benefitStartDate.isBefore(currentDate);
    }
}