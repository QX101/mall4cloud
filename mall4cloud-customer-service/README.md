# 智能客服语义理解模块

## 功能介绍

智能客服语义理解模块是mall4cloud电商平台的核心组件之一，提供自然语言意图识别、自动答疑、话术配置、人工客服切换等功能。

### 主要功能

1. **自然语言意图识别**
   - 基于规则的意图识别引擎
   - 支持商品查询、订单查询、物流查询等多种意图
   - 可扩展的意图类型

2. **自动答疑系统**
   - 对接商品数据库实现商品信息查询
   - 对接订单系统实现订单状态查询
   - 对接物流系统实现物流信息查询

3. **话术配置后台**
   - 灵活的话术配置管理
   - 支持按意图类型配置响应话术
   - 支持话术优先级设置

4. **人工客服无缝切换**
   - 自动识别用户转接人工的请求
   - 保持会话上下文
   - 支持人工客服状态管理

5. **会话记录同步**
   - 完整的会话记录保存
   - 支持会话历史查询
   - 实时同步会话状态

## 技术架构

### 模块结构

```
mall4cloud-customer-service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/mall4j/cloud/customer/
│   │   │       ├── CustomerServiceApplication.java  # 应用入口
│   │   │       ├── controller/                      # 控制器层
│   │   │       ├── entity/                          # 实体类
│   │   │       ├── intent/                          # 意图识别模块
│   │   │       ├── mapper/                          # 数据访问层
│   │   │       ├── service/                         # 服务层
│   │   │       └── vo/                              # 视图对象
│   │   └── resources/
│   │       └── bootstrap.yml                        # 配置文件
│   └── test/                                        # 测试代码
└── pom.xml                                          # Maven配置
```

### 核心组件

1. **IntentRecognizer** - 意图识别接口
2. **RuleBasedIntentRecognizer** - 基于规则的意图识别实现
3. **CustomerService** - 智能客服核心服务
4. **ScriptConfig** - 话术配置实体
5. **SessionRecord** - 会话记录实体

## 快速开始

### 环境要求

- JDK 17+
- Spring Boot 3.4.6
- MySQL 8.0+
- Nacos 2.4.3

### 安装与配置

1. **添加依赖**
   ```xml
   <dependency>
       <groupId>com.mall4j.cloud</groupId>
       <artifactId>mall4cloud-customer-service</artifactId>
       <version>1.0-SNAPSHOT</version>
   </dependency>
   ```

2. **配置数据库**
   ```sql
   -- 执行数据库脚本
   source db/mall4cloud_customer_service.sql
   ```

3. **启动服务**
   ```bash
   java -jar mall4cloud-customer-service.jar
   ```

## API接口

### 1. 处理用户消息

```
POST /api/cs/message
参数：
- userId: 用户ID
- sessionId: 会话ID
- userInput: 用户输入的自然语言文本
返回：智能客服响应
```

### 2. 识别用户意图

```
POST /api/cs/intent/recognize
参数：
- userInput: 用户输入的自然语言文本
返回：意图识别结果
```

### 3. 获取会话记录

```
GET /api/cs/session/{sessionId}/records
参数：
- sessionId: 会话ID
返回：会话记录列表
```

### 4. 切换到人工客服

```
POST /api/cs/session/{sessionId}/switch-human
参数：
- sessionId: 会话ID
- userId: 用户ID
返回：切换结果
```

## 意图类型

| 意图类型 | 描述 |
|---------|------|
| product_query | 商品查询 |
| order_query | 订单查询 |
| logistics_query | 物流查询 |
| return_refund | 退货退款 |
| price_inquiry | 价格查询 |
| stock_inquiry | 库存查询 |
| human_service | 人工服务 |
| unknown | 未知意图 |

## 话术配置

### 配置示例

```sql
INSERT INTO `cs_script_config` (`script_type`, `intent_type`, `content`, `priority`) VALUES
('response', 'product_query', '正在为您查询商品信息，请稍候...', 1);
```

## 扩展开发

### 添加新意图类型

1. 在`RuleBasedIntentRecognizer`中添加新的意图常量
2. 添加对应的正则表达式模式
3. 在`determineIntentType`方法中添加意图判断逻辑
4. 在`generateResponse`方法中添加响应处理逻辑

### 对接业务系统

在`CustomerServiceImpl`的响应处理方法中对接相应的业务系统API，例如：

```java
private String handleProductQuery(Map<String, Object> parameters) {
    String productName = parameters.getOrDefault("productName", "").toString();
    // 调用商品服务API查询商品信息
    Product product = productFeignClient.getProductByName(productName);
    // 生成响应
    return "商品\"" + product.getName() + "\"的价格是\"" + product.getPrice() + "\"元。";
}
```

## 注意事项

1. 意图识别规则可以根据实际业务需求进行扩展
2. 话术配置可以通过后台管理系统进行维护
3. 会话ID需要保证唯一，建议使用UUID生成
4. 生产环境建议使用更先进的意图识别技术（如机器学习、自然语言处理）

## 版本历史

- 1.0.0: 初始版本，基于规则的意图识别
- 1.1.0: 增加话术配置功能
- 1.2.0: 支持人工客服切换
- 1.3.0: 增加会话记录同步

## 贡献

欢迎提交Issue和Pull Request！

## 许可证

MIT License
