-- 小池商店系统测试数据

-- 插入测试商品数据
INSERT INTO xc_goods (id, goods_name, price, cost_price, description, create_by, create_time)
VALUES
('1', '香辣鸡腿堡', 15.00, 8.00, '经典香辣口味', 'admin', NOW()),
('2', '原味奶茶', 12.00, 5.00, '纯正奶茶', 'admin', NOW()),
('3', '薯条（中）', 8.00, 3.00, '酥脆可口', 'admin', NOW()),
('4', '可乐（中）', 9.00, 2.50, '冰镇可乐', 'admin', NOW()),
('5', '全家桶', 88.00, 45.00, '多人套餐', 'admin', NOW());

-- 插入测试销售数据（最近7天）
INSERT INTO xc_sales (id, goods_id, goods_name, price, cost_price, quantity, total_amount, profit, payment_method, sale_time, create_by, create_time)
VALUES
('101', '1', '香辣鸡腿堡', 15.00, 8.00, 2, 30.00, 14.00, 'wechat', DATE_ADD(NOW(), INTERVAL -1 DAY), 'admin', NOW()),
('102', '2', '原味奶茶', 12.00, 5.00, 1, 12.00, 7.00, 'alipay', DATE_ADD(NOW(), INTERVAL -1 DAY), 'admin', NOW()),
('103', '3', '薯条（中）', 8.00, 3.00, 3, 24.00, 15.00, 'cash', DATE_ADD(NOW(), INTERVAL -1 DAY), 'admin', NOW()),
('104', '1', '香辣鸡腿堡', 15.00, 8.00, 1, 15.00, 7.00, 'wechat', DATE_ADD(NOW(), INTERVAL -2 DAY), 'admin', NOW()),
('105', '4', '可乐（中）', 9.00, 2.50, 2, 18.00, 13.00, 'alipay', DATE_ADD(NOW(), INTERVAL -2 DAY), 'admin', NOW());

-- 插入测试日报汇总数据
INSERT INTO xc_daily_summary (id, summary_date, total_sales, total_profit, total_count, top_selling_goods, create_by, create_time)
VALUES
('201', DATE_FORMAT(DATE_ADD(NOW(), INTERVAL -1 DAY), '%Y-%m-%d'), 66.00, 36.00, 6, '[{"goodsName":"薯条（中）","quantity":3,"amount":24.00},{"goodsName":"香辣鸡腿堡","quantity":2,"amount":30.00},{"goodsName":"原味奶茶","quantity":1,"amount":12.00}]', 'admin', NOW()),
('202', DATE_FORMAT(DATE_ADD(NOW(), INTERVAL -2 DAY), '%Y-%m-%d'), 33.00, 20.00, 3, '[{"goodsName":"可乐（中）","quantity":2,"amount":18.00},{"goodsName":"香辣鸡腿堡","quantity":1,"amount":15.00}]', 'admin', NOW());
