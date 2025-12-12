-- 插入测试商品数据
INSERT INTO xc_goods (id, goods_name, price, cost_price, description, create_by, create_time)
VALUES 
('1', '煎饼果子', 15.00, 8.00, '经典早餐', 'admin', NOW()),
('2', '豆浆', 3.00, 1.00, '新鲜豆浆', 'admin', NOW()),
('3', '油条', 2.00, 0.80, '传统小吃', 'admin', NOW()),
('4', '包子', 2.50, 1.20, '猪肉馅', 'admin', NOW()),
('5', '粥', 4.00, 1.50, '小米粥', 'admin', NOW());

-- 插入测试销售数据（今天的数据）
INSERT INTO xc_sales (id, goods_id, goods_name, price, cost_price, quantity, total_amount, profit, payment_method, sale_time, create_by, create_time)
VALUES 
('101', '1', '煎饼果子', 15.00, 8.00, 3, 45.00, 21.00, 'wechat', NOW(), 'admin', NOW()),
('102', '2', '豆浆', 3.00, 1.00, 5, 15.00, 10.00, 'cash', NOW(), 'admin', NOW()),
('103', '3', '油条', 2.00, 0.80, 10, 20.00, 12.00, 'alipay', NOW(), 'admin', NOW());

-- 插入测试销售数据（昨天的数据）
INSERT INTO xc_sales (id, goods_id, goods_name, price, cost_price, quantity, total_amount, profit, payment_method, sale_time, create_by, create_time)
VALUES 
('201', '1', '煎饼果子', 15.00, 8.00, 5, 75.00, 35.00, 'wechat', DATE_SUB(NOW(), INTERVAL 1 DAY), 'admin', DATE_SUB(NOW(), INTERVAL 1 DAY)),
('202', '4', '包子', 2.50, 1.20, 8, 20.00, 10.40, 'cash', DATE_SUB(NOW(), INTERVAL 1 DAY), 'admin', DATE_SUB(NOW(), INTERVAL 1 DAY));

-- 插入测试日报汇总数据
INSERT INTO xc_daily_summary (id, summary_date, total_sales, total_profit, total_count, best_selling_goods, create_by, create_time)
VALUES 
('301', CURDATE(), 80.00, 43.00, 18, '{"goodsName":"油条","quantity":10}', 'admin', NOW()),
('302', DATE_SUB(CURDATE(), INTERVAL 1 DAY), 95.00, 45.40, 13, '{"goodsName":"煎饼果子","quantity":5}', 'admin', DATE_SUB(NOW(), INTERVAL 1 DAY));
