-- 商品表
CREATE TABLE `xc_goods` (
  `id` varchar(36) NOT NULL COMMENT '主键ID',
  `goods_name` varchar(100) NOT NULL COMMENT '商品名称',
  `price` decimal(10,2) NOT NULL COMMENT '销售单价',
  `cost_price` decimal(10,2) NOT NULL COMMENT '成本价',
  `description` varchar(255) DEFAULT NULL COMMENT '商品描述',
  `create_by` varchar(36) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(36) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='小吃店商品表';

-- 销售记录表
CREATE TABLE `xc_sales` (
  `id` varchar(36) NOT NULL COMMENT '主键ID',
  `goods_id` varchar(36) NOT NULL COMMENT '商品ID',
  `goods_name` varchar(100) NOT NULL COMMENT '商品名称',
  `price` decimal(10,2) NOT NULL COMMENT '销售单价',
  `cost_price` decimal(10,2) NOT NULL COMMENT '成本价',
  `quantity` int NOT NULL COMMENT '销售数量',
  `total_amount` decimal(10,2) NOT NULL COMMENT '销售总额',
  `profit` decimal(10,2) NOT NULL COMMENT '毛利',
  `payment_method` varchar(20) NOT NULL COMMENT '支付方式(wechat/cash/alipay)',
  `sale_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '销售时间',
  `create_by` varchar(36) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_goods_id` (`goods_id`),
  KEY `idx_sale_time` (`sale_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='小吃店销售记录表';

-- 日报汇总表
CREATE TABLE `xc_daily_summary` (
  `id` varchar(36) NOT NULL COMMENT '主键ID',
  `summary_date` date NOT NULL COMMENT '汇总日期',
  `total_sales` decimal(10,2) NOT NULL COMMENT '销售总额',
  `total_profit` decimal(10,2) NOT NULL COMMENT '总毛利',
  `total_count` int NOT NULL COMMENT '销售总数量',
  `best_selling_goods` varchar(100) DEFAULT NULL COMMENT '热销商品',
  `create_by` varchar(36) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_summary_date` (`summary_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='小吃店日报汇总表';

-- 创建支付方式字典表数据
INSERT INTO `sys_dict` (`id`, `dict_code`, `dict_name`, `description`, `create_by`, `create_time`, `update_by`, `update_time`) VALUES
('xc_payment_method', 'xc_payment_method', '支付方式', '小吃店支付方式', 'admin', NOW(), 'admin', NOW());

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `dict_code`, `item_text`, `item_value`, `sort_order`, `create_by`, `create_time`, `update_by`, `update_time`) VALUES
(UUID(), 'xc_payment_method', 'xc_payment_method', '微信', 'wechat', 1, 'admin', NOW(), 'admin', NOW()),
(UUID(), 'xc_payment_method', 'xc_payment_method', '现金', 'cash', 2, 'admin', NOW(), 'admin', NOW()),
(UUID(), 'xc_payment_method', 'xc_payment_method', '支付宝', 'alipay', 3, 'admin', NOW(), 'admin', NOW());