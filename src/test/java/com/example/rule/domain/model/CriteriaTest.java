package com.example.rule.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;

@DisplayName("條件資料測試")
class CriteriaTest {

    // 正向案例：基本功能測試
    @Test
    void shouldStoreAndRetrieveStringAttribute() {
        // Arrange
        Criteria criteria = new Criteria();
        String key = "testKey";
        String value = "testValue";

        // Act
        criteria.setAttribute(key, value);

        // Assert
        assertThat(criteria.getAttribute(key, String.class))
            .isPresent()
            .contains(value);
    }

    @Test
    void shouldStoreAndRetrieveIntegerAttribute() {
        // Arrange
        Criteria criteria = new Criteria();
        String key = "intKey";
        Integer value = 42;

        // Act
        criteria.setAttribute(key, value);

        // Assert
        assertThat(criteria.getAttribute(key, Integer.class))
            .isPresent()
            .contains(value);
    }

    @Test
    void shouldStoreAndRetrieveDateAttribute() {
        // Arrange
        Criteria criteria = new Criteria();
        String key = "dateKey";
        LocalDate value = LocalDate.now();

        // Act
        criteria.setAttribute(key, value);

        // Assert
        assertThat(criteria.getDateAttribute(key))
            .isPresent()
            .contains(value);
    }

    @Test
    void shouldSupportMethodChaining() {
        // Arrange
        Criteria criteria = new Criteria();

        // Act
        criteria.setAttribute("key1", "value1")
                .setAttribute("key2", "value2")
                .setAttribute("key3", "value3");

        // Assert
        assertThat(criteria.hasAttribute("key1")).isTrue();
        assertThat(criteria.hasAttribute("key2")).isTrue();
        assertThat(criteria.hasAttribute("key3")).isTrue();
        assertThat(criteria.getAttribute("key1", String.class))
            .isPresent()
            .contains("value1");
    }

    @Test
    void shouldOverwriteExistingAttribute() {
        // Arrange
        Criteria criteria = new Criteria();
        String key = "key";
        
        // Act
        criteria.setAttribute(key, "oldValue")
                .setAttribute(key, "newValue");

        // Assert
        assertThat(criteria.getAttribute(key, String.class))
            .isPresent()
            .contains("newValue");
    }

    // 反向案例：異常情況測試
    @Test
    void shouldReturnEmptyForNonexistentAttribute() {
        // Arrange
        Criteria criteria = new Criteria();
        String key = "nonexistent";

        // Act & Assert
        assertThat(criteria.getAttribute(key, String.class)).isEmpty();
        assertThat(criteria.getDateAttribute(key)).isEmpty();
        assertThat(criteria.hasAttribute(key)).isFalse();
    }

    @Test
    void shouldReturnEmptyForWrongAttributeType() {
        // Arrange
        Criteria criteria = new Criteria();
        String key = "key";
        criteria.setAttribute(key, "string value");

        // Act & Assert
        assertThat(criteria.getAttribute(key, Integer.class)).isEmpty();
        assertThat(criteria.getAttribute(key, LocalDate.class)).isEmpty();
    }

    @Test
    void shouldHandleNullValueGracefully() {
        // Arrange
        Criteria criteria = new Criteria();
        String key = "nullKey";

        // Act
        criteria.setAttribute(key, null);

        // Assert
        assertThat(criteria.hasAttribute(key)).isTrue();
        assertThat(criteria.getAttribute(key, Object.class)).isEmpty();
    }

    @Test
    void shouldHandleEmptyKeyGracefully() {
        // Arrange
        Criteria criteria = new Criteria();
        String emptyKey = "";

        // Act
        criteria.setAttribute(emptyKey, "value");

        // Assert
        assertThat(criteria.hasAttribute(emptyKey)).isTrue();
        assertThat(criteria.getAttribute(emptyKey, String.class))
            .isPresent()
            .contains("value");
    }

    @Test
    void shouldHandleSpecialCharactersInKey() {
        // Arrange
        Criteria criteria = new Criteria();
        String specialKey = "!@#$%^&*()";
        String value = "special";

        // Act
        criteria.setAttribute(specialKey, value);

        // Assert
        assertThat(criteria.hasAttribute(specialKey)).isTrue();
        assertThat(criteria.getAttribute(specialKey, String.class))
            .isPresent()
            .contains(value);
    }

    @Test
    void shouldHandleExtremeDateValues() {
        // Arrange
        Criteria criteria = new Criteria();
        LocalDate minDate = LocalDate.MIN;
        LocalDate maxDate = LocalDate.MAX;

        // Act & Assert
        criteria.setAttribute("minDate", minDate);
        criteria.setAttribute("maxDate", maxDate);

        assertThat(criteria.getDateAttribute("minDate"))
            .isPresent()
            .contains(minDate);
        assertThat(criteria.getDateAttribute("maxDate"))
            .isPresent()
            .contains(maxDate);
    }
}