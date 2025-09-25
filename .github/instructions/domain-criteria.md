# 領域條件實作計畫

> 更新時間：2025年9月25日

本文件追蹤專案中的業務規則實作進度與未來規劃。

## 概述
在規則引擎領域模型中實作條件模4. [x] 實作金融交易相關規則
   - [x] `TradeAmountLimitRule` - 交易金額限制驗證
   - [x] `TradeDateValidationRule` - 交易日期驗證  
   - [x] `CustomerIDValidationRule` - 客戶證號格式驗證

5. [ ] 更新單元測試
   - [x] 建立 `FinancialCriteriaTest` 測試金融交易功能
   - [ ] 更新原有 `CriteriaTest` 以測試新方法
   - [ ] 建立各規則類別的單元測試：
     - [ ] `TradeAmountLimitRuleTest`
     - [ ] `TradeDateValidationRuleTest` 
     - [ ] `CustomerIDValidationRuleTest`
   - [x] 撰寫 BenefitStartDate 類別的單元測試
   - 確保所有測試案例的覆蓋率評估特定業務規則。

## 需求說明

### 1. 建立 Criteria 類別
- [x] 在 `com.example.rule.domain.model` 套件中建立 `Criteria` 類別
- [x] 此類別將持有條件評估所需的資料
- [x] 支援金融交易資料格式：
  - 日期格式 (yyyyMMdd)
  - 金額格式 (支援逗號分隔符)
  - 字串、整數、BigDecimal 型別
- [x] 新增便利方法：
  - `setDateAttribute()` - 解析日期字串
  - `setAmountAttribute()` - 解析金額字串
  - `getStringAttribute()`, `getIntegerAttribute()`, `getBigDecimalAttribute()`
  - `getAllAttributes()`, `clear()`, `size()`

### 2. 建立 CriteriaCommand 介面
- 位置：`com.example.rule.domain.model`
- 介面名稱：`CriteriaCommand`
- 方法定義：
  ```java
  boolean execute(Criteria criteria);
  ```

### 3. 實作給付起始日檢核
- 建立實作 `CriteriaCommand` 介面的 `BenefitStartDate` 類別
- 位置：`com.example.rule.domain.model`
- 實作 `execute` 方法以評估給付起始日條件
- 回傳布林值表示條件是否符合

### 4. 單元測試
- 撰寫 `CriteriaTest` 測試類別：
  - 正向案例：
    - 測試屬性的設定與讀取
    - 測試不同型別的屬性處理
    - 測試方法鏈串接
  - 反向案例：
    - 測試屬性不存在的情況
    - 測試型別不匹配的情況
    - 測試空值處理
    - 測試日期格式無效的情況

- 撰寫 `BenefitStartDateTest` 測試類別：
  - 正向案例：
    - 測試給付日期晚於當前日期
    - 測試給付日期等於當前日期
    - 測試日期型別正確且完整
  - 反向案例：
    - 測試給付日期早於當前日期
    - 測試缺少給付日期參數
    - 測試缺少當前日期參數
    - 測試給付日期型別錯誤
    - 測試當前日期型別錯誤
    - 測試極端日期值（例如：最大/最小日期）

## 實作步驟

1. [x] 建立基礎 `Criteria` 類別
   - 定義必要的欄位和方法
   - 加入必要的驗證邏輯

2. [x] 建立 `CriteriaCommand` 介面
   - 定義單一 `execute` 方法
   - 加入適當的文件說明

3. [x] 實作 `BenefitStartDate` 類別
   - 實作 `CriteriaCommand` 介面
   - 加入給付起始日的業務邏輯檢核

4. [ ] 實作單元測試
   - 撰寫 Criteria 類別的單元測試
   - 撰寫 BenefitStartDate 類別的單元測試
   - 確保所有測試案例的覆蓋率

## 注意事項
- 遵循六角形架構原則
- 保持領域邏輯與外部相依性隔離
- 為所有元件加入適當的文件說明
- 考慮使用建造者模式來建立 Criteria 物件

## 待開發的業務規則

### 金融交易相關規則
- [ ] 交易金額限制規則
  - 定義單筆交易最低/最高金額
  - 依據客戶等級設定不同限額
  - 處理不同幣別的限額規則
  
- [ ] 手續費計算規則
  - 依據優惠類別計算手續費
  - 處理手續費編號對應的費率
  - 支援不同通路的手續費政策
  
- [ ] 匯率驗證規則
  - 驗證匯率類型（即期/遠期）
  - 檢查匯率基準（買入/賣出）
  - 驗證匯率合理性範圍
  
- [ ] 客戶資格驗證規則
  - 驗證客戶證號格式
  - 檢查客戶狀態和權限
  - 處理特殊客戶類別的限制
  
- [ ] 交易日期驗證規則
  - 驗證交易日期格式 (yyyyMMdd)
  - 檢查營業日限制
  - 處理假日和特殊日期規則

### 範例資料對應欄位
- 交易日期 (tradeDate): "20250922"
- 客戶證號 (customerID): "A213456788"
- 通路 (channel): "GMB"
- 優惠類別 (discountType): "手續費"
- 手續費編號 (feeCode): "CI001"
- 交易幣別 (currency): "VND"
- 匯率類型 (rateType): "即期"
- 匯率基準 (rateBase): "賣出"
- 交易金額 (tradeAmount): "1,000,000"

### 原保險相關規則 (後續開發)
- [ ] 保險年齡限制
  - 定義年齡上下限
  - 處理特殊年齡群體的規則
  
- [ ] 給付金額限制
  - 設定最低給付金額
  - 設定最高給付金額
  - 考慮不同保險種類的限制
  
- [ ] 投保期間限制
  - 定義最短投保期間
  - 定義最長投保期間
  - 處理特殊期間的規則
  
- [ ] 職業等級限制
  - 建立職業分級表
  - 定義各等級的承保規則
  - 處理特殊職業的除外規定
  
- [ ] 特殊身份限制
  - 定義特殊身份類別
  - 設定各類別的承保規則
  - 處理多重身份的情況
