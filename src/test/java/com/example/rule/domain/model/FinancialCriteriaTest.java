package com.example.rule.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;

@DisplayName("金融交易 Criteria 測試")
class FinancialCriteriaTest {

    @Test
    @DisplayName("應能正確解析日期字串格式 yyyyMMdd")
    void shouldParseDate() {
        // Arrange
        Criteria criteria = new Criteria();
        String dateString = "20250922";

        // Act
        criteria.setDateAttribute("tradeDate", dateString);

        // Assert
        assertThat(criteria.getDateAttribute("tradeDate"))
            .isPresent()
            .contains(LocalDate.of(2025, 9, 22));
    }

    @Test
    @DisplayName("應能正確解析含逗號的金額字串")
    void shouldParseAmountWithCommas() {
        // Arrange
        Criteria criteria = new Criteria();
        String amountString = "1,000,000";

        // Act
        criteria.setAmountAttribute("tradeAmount", amountString);

        // Assert
        assertThat(criteria.getBigDecimalAttribute("tradeAmount"))
            .isPresent()
            .contains(new BigDecimal("1000000"));
    }

    @Test
    @DisplayName("應能建立完整的金融交易資料")
    void shouldCreateCompleteFinancialTransaction() {
        // Arrange & Act
        Criteria criteria = new Criteria()
            .setDateAttribute("tradeDate", "20250922")
            .setAttribute("customerID", "A213456788")
            .setAttribute("channel", "GMB")
            .setAttribute("discountType", "手續費")
            .setAttribute("feeCode", "CI001")
            .setAttribute("currency", "VND")
            .setAttribute("rateType", "即期")
            .setAttribute("rateBase", "賣出")
            .setAmountAttribute("tradeAmount", "1,000,000");

        // Assert
        assertThat(criteria.getDateAttribute("tradeDate"))
            .isPresent()
            .contains(LocalDate.of(2025, 9, 22));
        
        assertThat(criteria.getStringAttribute("customerID"))
            .isPresent()
            .contains("A213456788");
            
        assertThat(criteria.getStringAttribute("channel"))
            .isPresent()
            .contains("GMB");
            
        assertThat(criteria.getBigDecimalAttribute("tradeAmount"))
            .isPresent()
            .contains(new BigDecimal("1000000"));
            
        assertThat(criteria.size()).isEqualTo(9);
    }

    @Test
    @DisplayName("日期格式錯誤時應拋出異常")
    void shouldThrowExceptionForInvalidDateFormat() {
        // Arrange
        Criteria criteria = new Criteria();
        String invalidDate = "2025-09-22";

        // Act & Assert
        assertThatThrownBy(() -> criteria.setDateAttribute("tradeDate", invalidDate))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid date format");
    }

    @Test
    @DisplayName("金額格式錯誤時應拋出異常")
    void shouldThrowExceptionForInvalidAmountFormat() {
        // Arrange
        Criteria criteria = new Criteria();
        String invalidAmount = "abc,def";

        // Act & Assert
        assertThatThrownBy(() -> criteria.setAmountAttribute("tradeAmount", invalidAmount))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Invalid amount format");
    }

    @Test
    @DisplayName("應能取得所有屬性的快照")
    void shouldGetAllAttributes() {
        // Arrange
        Criteria criteria = new Criteria()
            .setAttribute("key1", "value1")
            .setAttribute("key2", 123)
            .setAttribute("key3", new BigDecimal("456.78"));

        // Act
        var allAttributes = criteria.getAllAttributes();

        // Assert
        assertThat(allAttributes).hasSize(3);
        assertThat(allAttributes.get("key1")).isEqualTo("value1");
        assertThat(allAttributes.get("key2")).isEqualTo(123);
        assertThat(allAttributes.get("key3")).isEqualTo(new BigDecimal("456.78"));
        
        // 確保返回的是不可變的 Map
        assertThatThrownBy(() -> allAttributes.put("newKey", "newValue"))
            .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("應能清除所有屬性")
    void shouldClearAllAttributes() {
        // Arrange
        Criteria criteria = new Criteria()
            .setAttribute("key1", "value1")
            .setAttribute("key2", "value2");

        // Act
        criteria.clear();

        // Assert
        assertThat(criteria.size()).isZero();
        assertThat(criteria.hasAttribute("key1")).isFalse();
        assertThat(criteria.hasAttribute("key2")).isFalse();
    }
}