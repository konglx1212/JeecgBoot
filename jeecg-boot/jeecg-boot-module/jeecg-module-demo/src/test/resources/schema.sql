-- 测试数据库初始化脚本
-- H2数据库兼容模式

-- 商品分类表
CREATE TABLE IF NOT EXISTS xc_goods_category (
    id VARCHAR(32) PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL,
    category_code VARCHAR(50) NOT NULL,
    parent_id VARCHAR(32) DEFAULT '0',
    status INT DEFAULT 1,
    create_by VARCHAR(50),
    create_time TIMESTAMP,
    update_by VARCHAR(50),
    update_time TIMESTAMP,
    del_flag INT DEFAULT 0
);

-- 商品表
CREATE TABLE IF NOT EXISTS xc_goods (
    id VARCHAR(32) PRIMARY KEY,
    goods_name VARCHAR(200) NOT NULL,
    category_id VARCHAR(32),
    price DECIMAL(10,2) NOT NULL,
    cost_price DECIMAL(10,2) NOT NULL,
    unit VARCHAR(20),
    status INT DEFAULT 1,
    create_by VARCHAR(50),
    create_time TIMESTAMP,
    update_by VARCHAR(50),
    update_time TIMESTAMP,
    del_flag INT DEFAULT 0
);

-- 销售记录表
CREATE TABLE IF NOT EXISTS xc_sales (
    id VARCHAR(32) PRIMARY KEY,
    goods_id VARCHAR(32) NOT NULL,
    goods_name VARCHAR(200) NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    total_cost DECIMAL(10,2) NOT NULL,
    profit DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(20),
    sale_date DATE,
    create_by VARCHAR(50),
    create_time TIMESTAMP,
    update_by VARCHAR(50),
    update_time TIMESTAMP,
    del_flag INT DEFAULT 0
);

-- 日报汇总表
CREATE TABLE IF NOT EXISTS xc_daily_summary (
    id VARCHAR(32) PRIMARY KEY,
    summary_date DATE NOT NULL,
    total_sales DECIMAL(10,2) DEFAULT 0,
    total_cost DECIMAL(10,2) DEFAULT 0,
    total_profit DECIMAL(10,2) DEFAULT 0,
    transaction_count INT DEFAULT 0,
    total_quantity INT DEFAULT 0,
    cash_amount DECIMAL(10,2) DEFAULT 0,
    wechat_amount DECIMAL(10,2) DEFAULT 0,
    alipay_amount DECIMAL(10,2) DEFAULT 0,
    hot_products TEXT,
    remark TEXT,
    create_by VARCHAR(50),
    create_time TIMESTAMP,
    update_by VARCHAR(50),
    update_time TIMESTAMP,
    del_flag INT DEFAULT 0
);

-- 插入测试数据
INSERT INTO xc_goods_category (id, category_name, category_code, parent_id, status, create_by, create_time) VALUES
('cat1', '食品', 'FOOD', '0', 1, 'admin', CURRENT_TIMESTAMP),
('cat2', '饮料', 'DRINK', '0', 1, 'admin', CURRENT_TIMESTAMP),
('cat3', '日用品', 'DAILY', '0', 1, 'admin', CURRENT_TIMESTAMP);

INSERT INTO xc_goods (id, goods_name, category_id, price, cost_price, unit, status, create_by, create_time) VALUES
('goods1', '苹果', 'cat1', 5.00, 3.50, '斤', 1, 'admin', CURRENT_TIMESTAMP),
('goods2', '香蕉', 'cat1', 4.00, 2.80, '斤', 1, 'admin', CURRENT_TIMESTAMP),
('goods3', '可乐', 'cat2', 3.00, 2.00, '瓶', 1, 'admin', CURRENT_TIMESTAMP),
('goods4', '矿泉水', 'cat2', 2.00, 1.20, '瓶', 1, 'admin', CURRENT_TIMESTAMP),
('goods5', '牙膏', 'cat3', 15.00, 10.00, '支', 1, 'admin', CURRENT_TIMESTAMP);

-- 插入测试销售记录
INSERT INTO xc_sales (id, goods_id, goods_name, quantity, unit_price, total_amount, total_cost, profit, payment_method, sale_date, create_by, create_time) VALUES
('sale1', 'goods1', '苹果', 2, 5.00, 10.00, 7.00, 3.00, 'cash', CURRENT_DATE, 'admin', CURRENT_TIMESTAMP),
('sale2', 'goods2', '香蕉', 3, 4.00, 12.00, 8.40, 3.60, 'wechat', CURRENT_DATE, 'admin', CURRENT_TIMESTAMP),
('sale3', 'goods3', '可乐', 1, 3.00, 3.00, 2.00, 1.00, 'alipay', CURRENT_DATE, 'admin', CURRENT_TIMESTAMP);