package com.example.rule.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 代表規則引擎中的條件資料
 * 用於存放條件評估所需的各種資料
 * 支援金融交易相關的資料型別和格式
 */
public class Criteria {
    private final Map<String, Object> attributes;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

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
     * 取得字串類型的屬性值
     * @param key 屬性名稱
     * @return Optional 包裝的字串值
     */
    public Optional<String> getStringAttribute(String key) {
        return getAttribute(key, String.class);
    }

    /**
     * 取得整數類型的屬性值
     * @param key 屬性名稱
     * @return Optional 包裝的整數值
     */
    public Optional<Integer> getIntegerAttribute(String key) {
        return getAttribute(key, Integer.class);
    }

    /**
     * 取得 BigDecimal 類型的屬性值（用於金額計算）
     * @param key 屬性名稱
     * @return Optional 包裝的 BigDecimal 值
     */
    public Optional<BigDecimal> getBigDecimalAttribute(String key) {
        return getAttribute(key, BigDecimal.class);
    }

    /**
     * 從字串格式 (yyyyMMdd) 解析日期並設定
     * @param key 屬性名稱
     * @param dateString 格式為 yyyyMMdd 的日期字串
     * @return this Criteria 物件，支援串連呼叫
     * @throws IllegalArgumentException 當日期格式不正確時
     */
    public Criteria setDateAttribute(String key, String dateString) {
        try {
            LocalDate date = LocalDate.parse(dateString, DATE_FORMATTER);
            return setAttribute(key, date);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format. Expected yyyyMMdd, got: " + dateString, e);
        }
    }

    /**
     * 從字串解析金額並設定為 BigDecimal（移除逗號分隔符）
     * @param key 屬性名稱
     * @param amountString 金額字串（可包含逗號分隔符）
     * @return this Criteria 物件，支援串連呼叫
     * @throws IllegalArgumentException 當金額格式不正確時
     */
    public Criteria setAmountAttribute(String key, String amountString) {
        try {
            String cleanAmount = amountString.replace(",", "");
            BigDecimal amount = new BigDecimal(cleanAmount);
            return setAttribute(key, amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid amount format: " + amountString, e);
        }
    }

    /**
     * 檢查屬性是否存在
     * @param key 屬性名稱
     * @return 屬性是否存在
     */
    public boolean hasAttribute(String key) {
        return attributes.containsKey(key);
    }

    /**
     * 取得所有屬性的不可變視圖
     * @return 所有屬性的 Map
     */
    public Map<String, Object> getAllAttributes() {
        return Map.copyOf(attributes);
    }

    /**
     * 清除所有屬性
     * @return this Criteria 物件，支援串連呼叫
     */
    public Criteria clear() {
        attributes.clear();
        return this;
    }

    /**
     * 取得屬性數量
     * @return 屬性數量
     */
    public int size() {
        return attributes.size();
    }
}