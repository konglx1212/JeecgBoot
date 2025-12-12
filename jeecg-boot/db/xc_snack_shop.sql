-- 小吃店账本模块数据库表结构
-- 适用于JeecgBoot 3.7.0

-- 商品表
CREATE TABLE `xc_goods` (
  `id` varchar(36) NOT NULL COMMENT '主键',
  `goods_name` varchar(100) NOT NULL COMMENT '商品名称',
  `price` decimal(10,2) NOT NULL COMMENT '销售单价',
  `cost_price` decimal(10,2) NOT NULL COMMENT '成本价',
  `unit` varchar(20) DEFAULT '份' COMMENT '单位',
  `category` varchar(50) DEFAULT NULL COMMENT '商品分类',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态（1启用 0禁用）',
  `create_by` varchar(50) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(50) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `sys_org_code` varchar(64) DEFAULT NULL COMMENT '所属部门',
  PRIMARY KEY (`id`),
  KEY `idx_goods_name` (`goods_name`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- 销售记录表
CREATE TABLE `xc_sales` (
  `id` varchar(36) NOT NULL COMMENT '主键',
  `goods_id` varchar(36) NOT NULL COMMENT '商品ID',
  `goods_name` varchar(100) NOT NULL COMMENT '商品名称',
  `quantity` int(11) NOT NULL COMMENT '销售数量',
  `price` decimal(10,2) NOT NULL COMMENT '销售单价',
  `cost_price` decimal(10,2) NOT NULL COMMENT '成本价',
  `total_amount` decimal(10,2) NOT NULL COMMENT '销售金额',
  `total_cost` decimal(10,2) NOT NULL COMMENT '总成本',
  `profit` decimal(10,2) NOT NULL COMMENT '毛利',
  `payment_method` varchar(20) NOT NULL COMMENT '支付方式（wechat、alipay、cash）',
  `sale_date` date NOT NULL COMMENT '销售日期',
  `sale_time` datetime NOT NULL COMMENT '销售时间',
  `create_by` varchar(50) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `sys_org_code` varchar(64) DEFAULT NULL COMMENT '所属部门',
  PRIMARY KEY (`id`),
  KEY `idx_goods_id` (`goods_id`),
  KEY `idx_sale_date` (`sale_date`),
  KEY `idx_payment_method` (`payment_method`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='销售记录表';

-- 日报汇总表
CREATE TABLE `xc_daily_summary` (
  `id` varchar(36) NOT NULL COMMENT '主键',
  `summary_date` date NOT NULL COMMENT '汇总日期',
  `total_sales` decimal(10,2) DEFAULT '0.00' COMMENT '总销售额',
  `total_cost` decimal(10,2) DEFAULT '0.00' COMMENT '总成本',
  `total_profit` decimal(10,2) DEFAULT '0.00' COMMENT '总毛利',
  `total_orders` int(11) DEFAULT '0' COMMENT '总订单数',
  `wechat_amount` decimal(10,2) DEFAULT '0.00' COMMENT '微信收款金额',
  `alipay_amount` decimal(10,2) DEFAULT '0.00' COMMENT '支付宝收款金额',
  `cash_amount` decimal(10,2) DEFAULT '0.00' COMMENT '现金收款金额',
  `hot_goods` text COMMENT '热销商品JSON',
  `create_by` varchar(50) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(50) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `sys_org_code` varchar(64) DEFAULT NULL COMMENT '所属部门',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_summary_date` (`summary_date`),
  KEY `idx_summary_date` (`summary_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='日报汇总表';

-- 添加字典数据
INSERT INTO `sys_dict` (`id`, `dict_name`, `dict_code`, `description`, `del_flag`, `create_by`, `create_time`, `update_by`, `update_time`, `type`) VALUES 
('xc_payment_method', '支付方式', 'xc_payment_method', '小吃店支付方式', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `item_text`, `item_value`, `description`, `sort_order`, `status`, `create_by`, `create_time`, `update_by`, `update_time`) VALUES
('xc_payment_wechat', 'xc_payment_method', '微信', 'wechat', '微信支付', '1', '1', 'admin', NOW(), 'admin', NOW()),
('xc_payment_alipay', 'xc_payment_method', '支付宝', 'alipay', '支付宝支付', '2', '1', 'admin', NOW(), 'admin', NOW()),
('xc_payment_cash', 'xc_payment_method', '现金', 'cash', '现金支付', '3', '1', 'admin', NOW(), 'admin', NOW());

INSERT INTO `sys_dict` (`id`, `dict_name`, `dict_code`, `description`, `del_flag`, `create_by`, `create_time`, `update_by`, `update_time`, `type`) VALUES 
('xc_goods_status', '商品状态', 'xc_goods_status', '商品启用禁用状态', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO `sys_dict_item` (`id`, `dict_id`, `item_text`, `item_value`, `description`, `sort_order`, `status`, `create_by`, `create_time`, `update_by`, `update_time`) VALUES
('xc_status_enable', 'xc_goods_status', '启用', '1', '启用状态', '1', '1', 'admin', NOW(), 'admin', NOW()),
('xc_status_disable', 'xc_goods_status', '禁用', '0', '禁用状态', '2', '1', 'admin', NOW(), 'admin', NOW());