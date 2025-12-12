-- 创建商品表
CREATE TABLE xc_goods (
    id VARCHAR(36) PRIMARY KEY,
    goods_name VARCHAR(255) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    cost_price DECIMAL(10,2) NOT NULL,
    description VARCHAR(500),
    create_by VARCHAR(50),
    create_time DATETIME,
    update_by VARCHAR(50),
    update_time DATETIME
);

-- 创建销售记录表
CREATE TABLE xc_sales (
    id VARCHAR(36) PRIMARY KEY,
    goods_id VARCHAR(36) NOT NULL,
    goods_name VARCHAR(255) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    cost_price DECIMAL(10,2) NOT NULL,
    quantity INT NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    profit DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    sale_time DATETIME NOT NULL,
    create_by VARCHAR(50),
    create_time DATETIME
);

-- 创建日报汇总表
CREATE TABLE xc_daily_summary (
    id VARCHAR(36) PRIMARY KEY,
    summary_date DATE NOT NULL,
    total_sales DECIMAL(10,2) NOT NULL,
    total_profit DECIMAL(10,2) NOT NULL,
    total_count INT NOT NULL,
    best_selling_goods VARCHAR(500),
    create_by VARCHAR(50),
    create_time DATETIME,
    update_time DATETIME
);

-- 创建索引
CREATE INDEX idx_xc_sales_goods_id ON xc_sales(goods_id);
CREATE INDEX idx_xc_sales_sale_time ON xc_sales(sale_time);
CREATE INDEX idx_xc_daily_summary_date ON xc_daily_summary(summary_date);