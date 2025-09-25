package com.example.rule.domain.service.rule;

import com.example.rule.domain.model.Criteria;
import com.example.rule.domain.service.CriteriaCommand;
import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * 交易日期驗證規則
 * 驗證交易日期是否為有效的營業日
 */
public class TradeDateValidationRule implements CriteriaCommand {
    
    private static final String TRADE_DATE_KEY = "tradeDate";

    @Override
    public boolean execute(Criteria criteria) {
        // 檢查交易日期是否存在
        if (!criteria.hasAttribute(TRADE_DATE_KEY)) {
            return false;
        }

        // 取得交易日期
        LocalDate tradeDate = criteria.getDateAttribute(TRADE_DATE_KEY)
            .orElseThrow(() -> new IllegalArgumentException("Trade date is required"));

        if (tradeDate == null) {
            return false;
        }

        // 檢查日期不能是未來日期
        LocalDate today = LocalDate.now();
        if (tradeDate.isAfter(today)) {
            return false;
        }

        // 檢查日期不能太舊（例如：不能超過 30 天前）
        LocalDate thirtyDaysAgo = today.minusDays(30);
        if (tradeDate.isBefore(thirtyDaysAgo)) {
            return false;
        }

        // 檢查是否為營業日（排除週末）
        return isBusinessDay(tradeDate);
    }

    /**
     * 檢查是否為營業日
     * @param date 要檢查的日期
     * @return 是否為營業日
     */
    private boolean isBusinessDay(LocalDate date) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        // 排除週六和週日
        return dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY;
    }
}