package com.example.rule.domain.service.rule;

import com.example.rule.domain.model.Criteria;
import com.example.rule.domain.service.CriteriaCommand;
import java.util.regex.Pattern;

/**
 * 客戶證號驗證規則
 * 驗證客戶證號格式是否正確
 */
public class CustomerIDValidationRule implements CriteriaCommand {
    
    private static final String CUSTOMER_ID_KEY = "customerID";
    
    // 台灣身分證字號格式：英文字母 + 9 位數字
    private static final Pattern TAIWAN_ID_PATTERN = Pattern.compile("^[A-Z][0-9]{9}$");
    
    // 公司統編格式：8 位數字
    private static final Pattern COMPANY_ID_PATTERN = Pattern.compile("^[0-9]{8}$");

    @Override
    public boolean execute(Criteria criteria) {
        // 檢查客戶證號是否存在
        if (!criteria.hasAttribute(CUSTOMER_ID_KEY)) {
            return false;
        }

        // 取得客戶證號
        String customerID = criteria.getStringAttribute(CUSTOMER_ID_KEY)
            .orElseThrow(() -> new IllegalArgumentException("Customer ID is required"));

        if (customerID == null || customerID.trim().isEmpty()) {
            return false;
        }

        customerID = customerID.trim().toUpperCase();

        // 檢查是否符合台灣身分證字號格式
        if (TAIWAN_ID_PATTERN.matcher(customerID).matches()) {
            return validateTaiwanID(customerID);
        }

        // 檢查是否符合公司統編格式
        if (COMPANY_ID_PATTERN.matcher(customerID).matches()) {
            return validateCompanyID(customerID);
        }

        return false;
    }

    /**
     * 驗證台灣身分證字號
     * @param id 身分證字號
     * @return 是否有效
     */
    private boolean validateTaiwanID(String id) {
        // 簡化版驗證，實際應實作完整的檢查碼驗證
        // 這裡只檢查格式，實際專案中應加入檢查碼計算
        char firstChar = id.charAt(0);
        // 檢查首碼是否為有效的縣市代碼
        return firstChar >= 'A' && firstChar <= 'Z';
    }

    /**
     * 驗證公司統編
     * @param id 統一編號
     * @return 是否有效
     */
    private boolean validateCompanyID(String id) {
        // 簡化版驗證，實際應實作統編檢查碼驗證
        // 這裡只檢查格式，實際專案中應加入檢查碼計算
        return id.length() == 8 && id.chars().allMatch(Character::isDigit);
    }
}