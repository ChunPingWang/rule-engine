package com.example.rule.domain.service.rule;

import com.example.rule.domain.model.Criteria;
import com.example.rule.domain.service.CriteriaCommand;
import java.math.BigDecimal;

/**
 * 交易金額限制規則
 * 驗證交易金額是否在允許的範圍內
 */
public class TradeAmountLimitRule implements CriteriaCommand {
    
    private static final String TRADE_AMOUNT_KEY = "tradeAmount";
    private static final String CUSTOMER_LEVEL_KEY = "customerLevel";
    
    // 預設限額設定（實際應從配置檔案或資料庫載入）
    private static final BigDecimal DEFAULT_MIN_AMOUNT = new BigDecimal("1000");
    private static final BigDecimal DEFAULT_MAX_AMOUNT = new BigDecimal("10000000");
    private static final BigDecimal VIP_MAX_AMOUNT = new BigDecimal("50000000");

    @Override
    public boolean execute(Criteria criteria) {
        // 檢查必要屬性是否存在
        if (!criteria.hasAttribute(TRADE_AMOUNT_KEY)) {
            return false;
        }

        // 取得交易金額
        BigDecimal tradeAmount = criteria.getBigDecimalAttribute(TRADE_AMOUNT_KEY)
            .orElseThrow(() -> new IllegalArgumentException("Trade amount is required"));

        if (tradeAmount == null || tradeAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        // 檢查最低金額限制
        if (tradeAmount.compareTo(DEFAULT_MIN_AMOUNT) < 0) {
            return false;
        }

        // 根據客戶等級決定最高金額限制
        BigDecimal maxAmount = getMaxAmountByCustomerLevel(criteria);
        
        // 檢查最高金額限制
        return tradeAmount.compareTo(maxAmount) <= 0;
    }

    /**
     * 根據客戶等級取得最高交易金額限制
     * @param criteria 條件資料
     * @return 最高交易金額
     */
    private BigDecimal getMaxAmountByCustomerLevel(Criteria criteria) {
        String customerLevel = criteria.getStringAttribute(CUSTOMER_LEVEL_KEY)
            .orElse("NORMAL");
            
        return switch (customerLevel.toUpperCase()) {
            case "VIP", "PREMIUM" -> VIP_MAX_AMOUNT;
            default -> DEFAULT_MAX_AMOUNT;
        };
    }
}