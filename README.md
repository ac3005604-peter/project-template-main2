# 📋 必修課期末專題_周艾德

> 市集小幫手 類電商平台
> 
> 一個查詢 攤販 和其 販售商品物價的平台 (可擴充 線上電商 目前尚不處理金流)   

## 系統四大模組規劃
- **User 查詢**：目前純前端
- **Vendor 管理**：目前純前端
- **Admin 管理**：終端機版（0 進度，還沒做）
- **伺服器後端**：等學 SpringBoot
___

### admin管理 > 用終端機 查看所有資料
- CRUD 所有的 meta 設定 ( 商品類別標籤/ 平台/ 商圈 的創建)
- 盡量處理所有預先預判 未來可能需要處理的資訊
___

### user查詢  > 網頁版APP (APP開發成本較高，新用戶較難主動下載推廣)

- 基本查詢功能    選 線上/線下實體  > 選 商品大類/地區  > 選 商品中類/特定商圈  > 選 XX/特定攤販 > 顯示 電商資訊/攤販資訊 和其販售商品
- 可對商品評論留言 (評估是否需要登入才能評論，以及要顯示多久以前的評論 和 屏蔽留言機制)(商業邏輯未確定)
- 可以直接搜尋商品 (比價? 尚未開發) > 用商品找店家
- *加一些AI功能* ~~等真的變成產品才考慮 (token都是錢)~~
- 商品 增加 庫存資訊，就可以開發訂單 *(如果有串金流..就開始麻煩了...最後也得串物流ORZ.....)*
- ~~如果真的變成產品，可以加 廣告 或 推播促銷)~~
___

### vendor管理 > 網頁版APP (如果要練習做APP，會先做這個而不是user查詢)

- 登入  > 查看已開設攤販狀態 (或 開設新攤販和相關資訊)  > 進入特定攤販  > 商品管理 (或 建立新商品和相關資訊)
- 管理帳戶 (如果真的變成產品，才繼續擴充) > 刪除攤販或帳戶
- 查看系統公告.版本 / 提交 需求單 和 查看 需求開發進度
- **用AI自動更新當日販售商品售價** (希望能做到，才可能從side_project 變成真正的產品)
- 電商平台網站 建置副本到這個系統，並且即時更新(希望能做到)
- ~~(可能營利模式) 攤商儲值，才能使用AI功能。或屏蔽特定評論。或做廣告和促銷~~
___

### 伺服器 > 將上面三個融合起來


## 🏗️ 專案架構

```
project-template/
├── src/main/java/com/template/
│   ├── Main.java                  
│   ├── config/
│   │   └── DBUtil.java    
│   ├── model/
│   │   ├── entity/
│   │   │   ├── BaseEntity.java       
│   │   │   ├── IndustryAndMarket.java      
│   │   │   ├── Product.java     
│   │   │   ├── ProductReview.java     
│   │   │   ├── Profile.java     
│   │   │   ├── RequirementRequest.java      
│   │   │   └── Shop.java          
│   │   │   └── relation/         
│   │   │        ├── IMsAndProductRelation.java
│   │   │        ├── MarketCategory.java
│   │   │        ├── ProducrCategory.java
│   │   │        └── ProducrSubcategory.java
│   │   ├── enums/
│   │   │   ├── MarketType.java        
│   │   │   └── UserType.java          
│   │   ├── stats/
│   │   │   ├── BigPictureStats.java        
│   │   │   └── MarketPictureStata.java          
│   │   └── User.java                ← 使用者（可直接沿用）
│   ├── dao/
│   │   ├── supabase/
│   │   │   ├── CategoryDAO.java       
│   │   │   ├── DashboardDAO.java      
│   │   │   ├── IndustryAndMarketDAO.java        
│   │   │   └── ProfileDAO.java     
│   │   └── UserDAO.java             ← 使用者 CRUD（可直接沿用）
│   ├── service/
│   │   ├── DashboardService.java       
│   │   └── MarketService.java         
│   └── view/
│       └── MainView.java            ← CLI 選單（請改選單文字）
├── sql/
│   ├── init.sql                  
│   └── schema.sql                 
├── run.sh                           ← Mac/Linux 一鍵執行
└── run.bat                          ← Windows 一鍵執行
```

## 🚀 如何使用

### 1. 建立資料庫

```bash
# 建立 PostgresSQL 資料庫（Docker 方式）
docker run -d --name my_market_db -p 5487:5432 \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=localproject \
  postgres:17-alpine

# 匯入資料表(底下要修改)
psql -U postgres -h localhost -d localproject -f sql/schema.sql
```

### 2. 編譯 & 執行

```bash
chmod +x run.sh
./run.sh
```

### 3. 測試帳號

| 帳號 | 密碼 | 角色 |
|------|------|------|
| admin | admin | 管理者 |
| demo | demo | 一般使用者 |

## 📐 架構說明

```
View（畫面）  →  Service（邏輯）  →  DAO（資料庫）  →  PostgreSQL
  ↑ Scanner         ↑ 驗證/判斷         ↑ SQL/JDBC
  ↓ println         ↓ 回傳結果         ↓ 回傳 Model
```

### 各層職責

| 層 | 職責 | 可以做 | 不能做 |
|----|------|--------|--------|
| **View** | 使用者互動 | Scanner / println / 選單 | 寫 SQL |
| **Service** | 業務邏輯 | 驗證 / 計算 / 呼叫 DAO | 碰 Scanner |
| **DAO** | 資料存取 | SQL / JDBC / 回傳 Model | 業務判斷 |
| **Model** | 資料結構 | 屬性 / Getter / 業務方法 | 碰資料庫 |

## 📝 修改步驟（同學照做）

1. **改 package 名稱**：把 `com.admin_terminal` 改成 `com.你的專題`
2. **改 Enum**：`Category` → 你的分類、`Status` → 你的狀態流程
3. **改 Model**：`Item` → 你的核心物件（例如 `Rose`、`Room`、`Bill`）
4. **改 SQL**：`schema.sql` 裡的 `items` 表改成你的資料表
5. **改 DAO**：`ItemDAO` 的 SQL 和 `mapRow()` 對應新欄位
6. **改 Service**：驗證規則改成你的業務需求
7. **改 View**：選單文字和操作流程

## 📺 類別圖（Mermaid）


---
## 🐛 ERD欄位縮減版 (Entity-Relationship Diagram)
![ERD橫圖](./doc/images/專案ERD.svg)
https://mermaid.ai/app/projects/0cf20c16-c74e-4fc8-9244-e75ec48986fb/diagrams/7bd6ddb2-5947-4854-a8e5-a99cfdbb6d56/edit?shouldShowPopup=true&fromOnboarding=true
```mermaid
erDiagram
    profiles {
        uuid user_id PK
        bigint user_no UK
        text name
        text user_type
        text disable_reason_10_other_value
    }

    market_categories {
        bigint category_id PK
        varchar category_name
        text type
    }

    industry_and_markets {
        bigint mkid PK
        uuid mkuid UK
        uuid user_id FK
        bigint category_id FK
        text mk_name
        text mk_type_6_other_value
    }

    product_categories {
        bigint category_id PK
        varchar category_name UK
    }

    market_category_relations {
        bigint id PK
        uuid market_uid FK
        bigint category_id FK
    }

    product_subcategories {
        bigint subcategory_id PK
        bigint category_id FK
        varchar subcategory_name
        text group_name
    }

    shops {
        bigint spid PK
        uuid spuid UK
        uuid user_id FK
        uuid mkuid FK
        bigint shop_type FK
        text sp_name_18_other_value
    }

    products {
        bigint pdid PK
        uuid pduid UK
        uuid spuid FK
        uuid seller_id FK
        bigint subcategory_id FK
        text pd_name
        int price_origin_13_other_value
    }

    pd_reviews {
        uuid rwuid PK
        uuid pduid FK
        uuid user_uid
        text comment
        boolean tag1_11_other_value
    }

    plans {
        bigint id PK
        uuid user_id
        text title
        int priority_5_other_value
    }

    market_categories ||--o{ industry_and_markets : "大類-裡面包含了多個"
    industry_and_markets ||--o{ market_category_relations : "市集/攤商(中類) 多對多對照表"
    
    profiles ||--o{ industry_and_markets : "admin建立"
    profiles ||--o{ shops : "seller擁有的shops"
    profiles ||--o{ products : "seller上架"
    profiles ||--o{ pd_reviews : "user留言"
    profiles ||--o{ plans : "seller的需求單"

    industry_and_markets ||--o{ shops : "裡面有多個"
    shops }o--|| product_categories: "的主要商品類別"
    shops ||--o{ products : "販售多種"
    
    product_categories ||--o{ market_category_relations : "多對多對照表"
    product_categories ||--o{ product_subcategories : "包含的子類別"
    
    products }o--|| product_subcategories : "屬於何種"
    products ||--o{ pd_reviews : "的評論s"
```

    




## 🤷‍♂️ 流程圖(AI版 非正式)

```mermaid
flowchart TD
    Start([啟動 Admin 終端機系統]) --> MainMenu{"主選單：請選擇管理模組"}

    MainMenu -->|1. 基礎大設定管理| CatMenu{選擇設定項目}
    MainMenu -->|2. 商圈與市集管理| MarketMenu[CRUD 商圈/市集<br/>industry_and_markets]
    MainMenu -->|3. 攤販資料管理| SellerMenu[CRUD 攤販與審核狀態<br/>sellers]
    MainMenu -->|4. 商品與評價管理| ProdMenu[CRUD 商品與下架違規評論<br/>products / pd_reviews]
    MainMenu -->|0. 離開系統| End([結束程式並關閉連線])

    CatMenu -->|1-1| MCat[CRUD 市集類別<br/>market_categories]
    CatMenu -->|1-2| PCat[CRUD 商品大類與子類<br/>product_categories / subcategories]
    CatMenu -->|0. 返回| MainMenu

    MCat --> Action{執行操作}
    PCat --> Action
    MarketMenu --> Action
    SellerMenu --> Action
    ProdMenu --> Action

    Action -->|C| Create[新增資料 INSERT]
    Action -->|R| Read[查詢列表 SELECT]
    Action -->|U| Update[修改內容/上下架狀態 UPDATE]
    Action -->|D| Delete[軟刪除 is_active = false]

    Create --> MainMenu
    Read --> MainMenu
    Update --> MainMenu
    Delete --> MainMenu
```

```mermaid
classDiagram
    class User {
        -int id
        -String username
        -String role
        +isAdmin() boolean
    }
    class Item {
        -int id
        -String name
        -Category category
        -Status status
        -String description
        -int priority
        +archive() void
        +display() String
    }
    class Category {
        <<enumeration>>
        GENERAL
        URGENT
        IMPORTANT
        LOW
    }
    class Status {
        <<enumeration>>
        ACTIVE
        ARCHIVED
        DELETED
    }
    class UserDAO {
        +register() int
        +login() User
    }
    class ItemDAO {
        +insert() int
        +findById() Item
        +findByOwner() List~Item~
        +update() boolean
        +softDelete() boolean
    }
    class ItemService {
        +createItem() List~String~
        +getMyItems() List~Item~
        +updateItem() boolean
        +deleteItem() boolean
    }
    class MainView {
        -Scanner scanner
        -User currentUser
        +start() void
    }

    Item --> Category
    Item --> Status
    MainView --> ItemService
    ItemService --> ItemDAO
    MainView --> UserDAO
    ItemDAO ..> Item : creates
    UserDAO ..> User : creates
```

## 📊 ERD（Mermaid）

```mermaid
erDiagram
    users ||--o{ items : owns
    items ||--o{ item_logs : has

    users {
        int id PK
        string username UK
        string password_hash
        string role
    }
    items {
        int id PK
        string name
        string category
        string status
        string description
        int priority
        int owner_id FK
    }
    item_logs {
        int id PK
        int item_id FK
        string action
        string note
    }
```


## Demo

![demo1](./doc/images/demo1.png)