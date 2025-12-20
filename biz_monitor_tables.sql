-- 业务指标快照表
CREATE TABLE `biz_monitor_metric` (
  `id` varchar(32) NOT NULL COMMENT '主键ID',
  `metric_code` varchar(100) NOT NULL COMMENT '指标编码',
  `metric_name` varchar(200) NOT NULL COMMENT '指标名称',
  `metric_value` decimal(20,6) NOT NULL COMMENT '指标值',
  `metric_unit` varchar(50) DEFAULT NULL COMMENT '指标单位',
  `biz_type` varchar(100) DEFAULT NULL COMMENT '业务类型',
  `biz_id` varchar(32) DEFAULT NULL COMMENT '业务ID',
  `snapshot_time` datetime NOT NULL COMMENT '快照时间',
  `create_by` varchar(32) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(32) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_metric_code` (`metric_code`),
  KEY `idx_snapshot_time` (`snapshot_time`),
  KEY `idx_biz_type` (`biz_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务指标快照表';

-- 预警规则表
CREATE TABLE `biz_alert_rule` (
  `id` varchar(32) NOT NULL COMMENT '主键ID',
  `rule_code` varchar(100) NOT NULL COMMENT '规则编码',
  `rule_name` varchar(200) NOT NULL COMMENT '规则名称',
  `metric_code` varchar(100) NOT NULL COMMENT '关联指标编码',
  `threshold_type` varchar(50) NOT NULL COMMENT '阈值类型（大于、小于、等于、区间）',
  `threshold_value` varchar(200) NOT NULL COMMENT '阈值',
  `alert_level` varchar(50) NOT NULL COMMENT '预警级别（紧急、重要、一般）',
  `notify_ways` varchar(200) DEFAULT NULL COMMENT '通知方式（微信/短信/站内信，多个用逗号分隔）',
  `shield_start_time` time DEFAULT NULL COMMENT '屏蔽开始时间',
  `shield_end_time` time DEFAULT NULL COMMENT '屏蔽结束时间',
  `is_enabled` tinyint(1) DEFAULT '1' COMMENT '是否启用（1：启用，0：禁用）',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` varchar(32) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(32) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_rule_code` (`rule_code`),
  KEY `idx_metric_code` (`metric_code`),
  KEY `idx_is_enabled` (`is_enabled`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预警规则表';