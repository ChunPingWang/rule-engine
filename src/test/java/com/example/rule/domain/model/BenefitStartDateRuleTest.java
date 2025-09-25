package com.example.rule.domain.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.rule.domain.service.rule.BenefitStartDateRule;

import org.junit.jupiter.api.DisplayName;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;

@DisplayName("給付起始日檢核測試")
class BenefitStartDateRuleTest {

    private BenefitStartDateRule benefitStartDate;
    private Criteria criteria;
    private static final String BENEFIT_START_DATE_KEY = "benefitStartDate";
    private static final String CURRENT_DATE_KEY = "currentDate";

    @BeforeEach
    void setUp() {
        benefitStartDate = new BenefitStartDateRule();
        criteria = new Criteria();
    }

    // 正向案例測試
    @Test
    @DisplayName("給付日期晚於當前日期時應通過")
    void shouldPassWhenBenefitStartDateIsAfterCurrentDate() {
        // Arrange
        LocalDate currentDate = LocalDate.now();
        LocalDate startDate = currentDate.plusDays(1);
        criteria.setAttribute(CURRENT_DATE_KEY, currentDate)
                .setAttribute(BENEFIT_START_DATE_KEY, startDate);

        // Act
        boolean result = benefitStartDate.execute(criteria);

        // Assert
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("給付日期等於當前日期時應通過")
    void shouldPassWhenBenefitStartDateEqualsCurrentDate() {
        // Arrange
        LocalDate currentDate = LocalDate.now();
        criteria.setAttribute(CURRENT_DATE_KEY, currentDate)
                .setAttribute(BENEFIT_START_DATE_KEY, currentDate);

        // Act
        boolean result = benefitStartDate.execute(criteria);

        // Assert
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("給付日期為最大可能日期時應通過")
    void shouldPassWithMaximumDate() {
        // Arrange
        LocalDate currentDate = LocalDate.now();
        LocalDate maxDate = LocalDate.MAX;
        criteria.setAttribute(CURRENT_DATE_KEY, currentDate)
                .setAttribute(BENEFIT_START_DATE_KEY, maxDate);

        // Act
        boolean result = benefitStartDate.execute(criteria);

        // Assert
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("給付日期比當前日期多一年時應通過")
    void shouldPassWhenBenefitStartDateIsOneYearAfter() {
        // Arrange
        LocalDate currentDate = LocalDate.now();
        LocalDate startDate = currentDate.plusYears(1);
        criteria.setAttribute(CURRENT_DATE_KEY, currentDate)
                .setAttribute(BENEFIT_START_DATE_KEY, startDate);

        // Act
        boolean result = benefitStartDate.execute(criteria);

        // Assert
        assertThat(result).isTrue();
    }

    // 反向案例測試
    @Test
    @DisplayName("給付日期早於當前日期時應失敗")
    void shouldFailWhenBenefitStartDateIsBeforeCurrentDate() {
        // Arrange
        LocalDate currentDate = LocalDate.now();
        LocalDate startDate = currentDate.minusDays(1);
        criteria.setAttribute(CURRENT_DATE_KEY, currentDate)
                .setAttribute(BENEFIT_START_DATE_KEY, startDate);

        // Act
        boolean result = benefitStartDate.execute(criteria);

        // Assert
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("缺少給付起始日參數時應失敗")
    void shouldFailWhenBenefitStartDateIsMissing() {
        // Arrange
        criteria.setAttribute(CURRENT_DATE_KEY, LocalDate.now());

        // Act
        boolean result = benefitStartDate.execute(criteria);

        // Assert
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("缺少當前日期參數時應失敗")
    void shouldFailWhenCurrentDateIsMissing() {
        // Arrange
        criteria.setAttribute(BENEFIT_START_DATE_KEY, LocalDate.now());

        // Act
        boolean result = benefitStartDate.execute(criteria);

        // Assert
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("給付日期為無效型別時應拋出異常")
    void shouldThrowExceptionWhenBenefitStartDateIsInvalidType() {
        // Arrange
        criteria.setAttribute(BENEFIT_START_DATE_KEY, "invalid date")
                .setAttribute(CURRENT_DATE_KEY, LocalDate.now());

        // Act & Assert
        assertThatThrownBy(() -> benefitStartDate.execute(criteria))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Benefit start date is required");
    }

    @Test
    @DisplayName("當前日期為無效型別時應拋出異常")
    void shouldThrowExceptionWhenCurrentDateIsInvalidType() {
        // Arrange
        criteria.setAttribute(BENEFIT_START_DATE_KEY, LocalDate.now())
                .setAttribute(CURRENT_DATE_KEY, "invalid date");

        // Act & Assert
        assertThatThrownBy(() -> benefitStartDate.execute(criteria))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Current date is required");
    }

    @Test
    @DisplayName("給付日期為最小可能日期時應失敗")
    void shouldFailWithMinimumDate() {
        // Arrange
        LocalDate currentDate = LocalDate.now();
        LocalDate minDate = LocalDate.MIN;
        criteria.setAttribute(CURRENT_DATE_KEY, currentDate)
                .setAttribute(BENEFIT_START_DATE_KEY, minDate);

        // Act
        boolean result = benefitStartDate.execute(criteria);

        // Assert
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("給付日期為空值時應失敗")
    void shouldFailWhenBenefitStartDateIsNull() {
        // Arrange
        criteria.setAttribute(CURRENT_DATE_KEY, LocalDate.now())
                .setAttribute(BENEFIT_START_DATE_KEY, null);

        // Act & Assert
        assertThatThrownBy(() -> benefitStartDate.execute(criteria))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Benefit start date is required");
    }

    @Test
    @DisplayName("當前日期為空值時應失敗")
    void shouldFailWhenCurrentDateIsNull() {
        // Arrange
        criteria.setAttribute(BENEFIT_START_DATE_KEY, LocalDate.now())
                .setAttribute(CURRENT_DATE_KEY, null);

        // Act & Assert
        assertThatThrownBy(() -> benefitStartDate.execute(criteria))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Current date is required");
    }
}