-- 创建商品表 xc_goods
CREATE TABLE `xc_goods` (
  `id` varchar(36) NOT NULL COMMENT '主键',
  `goods_name` varchar(255) NOT NULL COMMENT '商品名称',
  `price` decimal(10,2) NOT NULL COMMENT '销售单价',
  `cost_price` decimal(10,2) NOT NULL COMMENT '成本价',
  `description` varchar(500) DEFAULT NULL COMMENT '商品描述',
  `create_by` varchar(36) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(36) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `sys_org_code` varchar(64) DEFAULT NULL COMMENT '所属部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- 创建销售记录表 xc_sales
CREATE TABLE `xc_sales` (
  `id` varchar(36) NOT NULL COMMENT '主键',
  `goods_id` varchar(36) NOT NULL COMMENT '商品ID',
  `goods_name` varchar(255) NOT NULL COMMENT '商品名称',
  `price` decimal(10,2) NOT NULL COMMENT '销售单价',
  `cost_price` decimal(10,2) NOT NULL COMMENT '成本价',
  `quantity` int(11) NOT NULL COMMENT '销售数量',
  `total_amount` decimal(10,2) NOT NULL COMMENT '销售总额',
  `profit` decimal(10,2) NOT NULL COMMENT '毛利',
  `payment_method` varchar(20) NOT NULL COMMENT '支付方式(wechat:微信,cash:现金,alipay:支付宝)',
  `sale_time` datetime NOT NULL COMMENT '销售时间',
  `create_by` varchar(36) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(36) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `sys_org_code` varchar(64) DEFAULT NULL COMMENT '所属部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='销售记录表';

-- 创建日报汇总表 xc_daily_summary
CREATE TABLE `xc_daily_summary` (
  `id` varchar(36) NOT NULL COMMENT '主键',
  `summary_date` varchar(10) NOT NULL COMMENT '汇总日期(YYYY-MM-DD)',
  `total_amount` decimal(10,2) NOT NULL COMMENT '销售总额',
  `total_profit` decimal(10,2) NOT NULL COMMENT '总毛利',
  `total_quantity` int(11) NOT NULL COMMENT '销售总数量',
  `top_selling_goods` text DEFAULT NULL COMMENT '热销商品(JSON格式)',
  `create_by` varchar(36) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(36) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `sys_org_code` varchar(64) DEFAULT NULL COMMENT '所属部门',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_summary_date` (`summary_date`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='日报汇总表';

-- 添加索引优化查询性能
CREATE INDEX `idx_goods_name` ON `xc_goods` (`goods_name`);
CREATE INDEX `idx_sale_time` ON `xc_sales` (`sale_time`);
CREATE INDEX `idx_goods_id` ON `xc_sales` (`goods_id`);
CREATE INDEX `idx_payment_method` ON `xc_sales` (`payment_method`);
