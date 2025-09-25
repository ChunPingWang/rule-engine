package com.example.rule.domain.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 代表規則引擎中的條件資料
 * 用於存放條件評估所需的各種資料
 */
public class Criteria {
    private final Map<String, Object> attributes;

    public Criteria() {
        this.attributes = new HashMap<>();
    }

    /**
     * 設定屬性值
     * @param key 屬性名稱
     * @param value 屬性值
     * @return this Criteria 物件，支援串連呼叫
     */
    public Criteria setAttribute(String key, Object value) {
        attributes.put(key, value);
        return this;
    }

    /**
     * 取得特定類型的屬性值
     * @param key 屬性名稱
     * @param type 屬性值的類別
     * @return Optional 包裝的屬性值
     */
    public <T> Optional<T> getAttribute(String key, Class<T> type) {
        if (!attributes.containsKey(key)) {
            return Optional.empty();
        }
        Object value = attributes.get(key);
        // 如果值為 null，返回包含 null 的 Optional
        if (value == null) {
            return Optional.ofNullable(null);
        }
        // 如果值不是期望的類型，返回空的 Optional
        if (!type.isInstance(value)) {
            return Optional.empty();
        }
        return Optional.of(type.cast(value));
    }

    /**
     * 取得日期類型的屬性值
     * @param key 屬性名稱
     * @return Optional 包裝的 LocalDate 值
     */
    public Optional<LocalDate> getDateAttribute(String key) {
        return getAttribute(key, LocalDate.class);
    }

    /**
     * 檢查屬性是否存在
     * @param key 屬性名稱
     * @return 屬性是否存在
     */
    public boolean hasAttribute(String key) {
        return attributes.containsKey(key);
    }
}