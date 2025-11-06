-- 智能客服模块数据库表结构

-- 话术配置表
CREATE TABLE `cs_script_config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `script_type` varchar(50) NOT NULL COMMENT '话术类型',
  `intent_type` varchar(50) NOT NULL COMMENT '意图类型',
  `content` text NOT NULL COMMENT '话术内容',
  `priority` int(11) NOT NULL DEFAULT '0' COMMENT '优先级',
  `is_enabled` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否启用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_intent_type` (`intent_type`),
  KEY `idx_script_type` (`script_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='话术配置表';

-- 会话记录表
CREATE TABLE `cs_session_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `user_name` varchar(100) DEFAULT NULL COMMENT '用户名',
  `customer_service_id` bigint(20) DEFAULT NULL COMMENT '客服ID',
  `customer_service_name` varchar(100) DEFAULT NULL COMMENT '客服名称',
  `session_id` varchar(100) NOT NULL COMMENT '会话ID',
  `content` text NOT NULL COMMENT '消息内容',
  `message_type` tinyint(1) NOT NULL COMMENT '消息类型：1-用户消息，2-机器人消息，3-人工客服消息',
  `intent_type` varchar(50) DEFAULT NULL COMMENT '意图类型',
  `is_read` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已读',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_session_id` (`session_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会话记录表';

-- 客服信息表
CREATE TABLE `cs_customer_service` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `name` varchar(100) NOT NULL COMMENT '客服名称',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：1-在线，2-忙碌，3-离线',
  `last_login_time` datetime DEFAULT NULL COMMENT '最后登录时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客服信息表';

-- 意图配置表
CREATE TABLE `cs_intent_config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `intent_type` varchar(50) NOT NULL COMMENT '意图类型',
  `intent_name` varchar(100) NOT NULL COMMENT '意图名称',
  `description` varchar(255) DEFAULT NULL COMMENT '意图描述',
  `is_enabled` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否启用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_intent_type` (`intent_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='意图配置表';

-- 初始化意图配置数据
INSERT INTO `cs_intent_config` (`intent_type`, `intent_name`, `description`) VALUES
('product_query', '商品查询', '查询商品相关信息'),
('order_query', '订单查询', '查询订单相关信息'),
('logistics_query', '物流查询', '查询物流相关信息'),
('return_refund', '退货退款', '处理退货退款相关问题'),
('price_inquiry', '价格查询', '查询商品价格'),
('stock_inquiry', '库存查询', '查询商品库存'),
('human_service', '人工服务', '转接人工客服'),
('unknown', '未知意图', '无法识别的意图');

-- 初始化话术配置数据
INSERT INTO `cs_script_config` (`script_type`, `intent_type`, `content`, `priority`) VALUES
('response', 'unknown', '抱歉，我不太明白您的意思。您可以尝试询问关于商品、订单、物流等方面的问题，或者输入"人工"转接人工客服。', 1),
('response', 'human_service', '正在为您转接人工客服，请稍候...', 1),
('response', 'product_query', '请告诉我您想查询的商品名称，我会为您提供相关信息。', 1),
('response', 'order_query', '请提供您的订单号，我会为您查询订单状态。', 1);
