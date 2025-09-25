# 領域條件實作計畫

## 概述
在規則引擎領域模型中實作條件模式，用於評估特定業務規則。

## 需求說明

### 1. 建立 Criteria 類別
- 在 `com.example.rule.domain.model` 套件中建立 `Criteria` 類別
- 此類別將持有條件評估所需的資料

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
