# 業務規則需求清單

## 核心元件說明

### Criteria（條件資料模型）
- 規則評估的核心值物件
- 建構後不可變動
- 使用 Optional 進行空值安全處理
- 提供型別安全的屬性存取方法
- 支援的資料型別：
  - String
  - Integer
  - LocalDate
  - 其他基本資料型別

### CriteriaCommand（條件命令介面）
- 規則評估的函數介面
- 單一方法：`boolean execute(Criteria criteria)`
- 每個實作類別代表一個特定業務規則
- 職責：
  1. 驗證輸入資料的完整性
  2. 執行特定的業務規則邏輯
  3. 回傳規則評估結果

## 給付起始日條件 (Benefit Start Date)

### 業務規則
1. 給付起始日不得早於當前日期
2. 給付起始日為必填項目
3. 當前日期為必填項目

### 資料需求
- benefitStartDate: 給付起始日（LocalDate 格式）
- currentDate: 當前日期（LocalDate 格式）

### 驗證規則
1. 若缺少任一必填項目，驗證結果為 false
2. 給付起始日若早於當前日期，驗證結果為 false
3. 給付起始日若等於或晚於當前日期，驗證結果為 true

### 錯誤處理
- 當給付起始日為空時，拋出 IllegalArgumentException，錯誤訊息："Benefit start date is required"
- 當當前日期為空時，拋出 IllegalArgumentException，錯誤訊息："Current date is required"

## 待開發的業務規則
1. 保險年齡限制
2. 給付金額上下限
3. 投保期間限制
4. 職業等級限制
5. 特殊身份限制

注意：本文件將持續更新，隨著新的業務規則被識別和實作。