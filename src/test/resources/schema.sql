-- 小池商店系统数据表结构

-- 商品表
CREATE TABLE IF NOT EXISTS xc_goods (
    id VARCHAR(36) NOT NULL COMMENT '主键ID',
    goods_name VARCHAR(255) NOT NULL COMMENT '商品名称',
    price DECIMAL(10,2) NOT NULL COMMENT '销售单价',
    cost_price DECIMAL(10,2) NOT NULL COMMENT '成本价',
    description VARCHAR(500) COMMENT '商品描述',
    create_by VARCHAR(50) COMMENT '创建人',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(50) COMMENT '更新人',
    update_time DATETIME COMMENT '更新时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='小吃店商品表';

-- 创建商品表索引
CREATE INDEX idx_xc_goods_name ON xc_goods(goods_name);

-- 销售记录表
CREATE TABLE IF NOT EXISTS xc_sales (
    id VARCHAR(36) NOT NULL COMMENT '主键ID',
    goods_id VARCHAR(36) NOT NULL COMMENT '商品ID',
    goods_name VARCHAR(255) NOT NULL COMMENT '商品名称',
    price DECIMAL(10,2) NOT NULL COMMENT '销售单价',
    cost_price DECIMAL(10,2) NOT NULL COMMENT '成本价',
    quantity INT NOT NULL COMMENT '销售数量',
    total_amount DECIMAL(10,2) NOT NULL COMMENT '销售总额',
    profit DECIMAL(10,2) NOT NULL COMMENT '毛利',
    payment_method VARCHAR(20) NOT NULL COMMENT '支付方式',
    sale_time DATETIME NOT NULL COMMENT '销售时间',
    create_by VARCHAR(50) COMMENT '创建人',
    create_time DATETIME COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='小吃店销售记录表';

-- 创建销售表索引
CREATE INDEX idx_xc_sales_time ON xc_sales(sale_time);
CREATE INDEX idx_xc_sales_goods_id ON xc_sales(goods_id);
CREATE INDEX idx_xc_sales_payment ON xc_sales(payment_method);

-- 日报汇总表
CREATE TABLE IF NOT EXISTS xc_daily_summary (
    id VARCHAR(36) NOT NULL COMMENT '主键ID',
    summary_date DATE NOT NULL COMMENT '汇总日期',
    total_sales DECIMAL(10,2) NOT NULL COMMENT '销售总额',
    total_profit DECIMAL(10,2) NOT NULL COMMENT '总毛利',
    total_count INT NOT NULL COMMENT '销售总数量',
    top_selling_goods TEXT COMMENT '热销商品JSON',
    create_by VARCHAR(50) COMMENT '创建人',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY idx_summary_date (summary_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='小吃店日报汇总表';

-- 创建日报汇总表索引
CREATE INDEX idx_xc_daily_summary_date ON xc_daily_summary(summary_date);
