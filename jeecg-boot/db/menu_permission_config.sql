-- 小超超市管理系统菜单配置
-- 创建小超超市管理模块的菜单结构

-- 一级菜单：小超超市管理
INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_root', '0', '小超超市管理', '/xc', 'layouts/RouteView', 'xc_root', '/xc/goods', '0', NULL, '0', 100, '0', 'shop', '1', '0', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

-- 二级菜单：商品管理
INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_goods', 'xc_root', '商品管理', '/xc/goods', 'demo/xc/goods/index', 'xc_goods', NULL, '0', NULL, '0', 1, '0', 'shopping', '1', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

-- 二级菜单：销售记录
INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_sales', 'xc_root', '销售记录', '/xc/sales', 'demo/xc/sales/index', 'xc_sales', NULL, '0', NULL, '0', 2, '0', 'transaction', '1', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

-- 二级菜单：日报汇总
INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_daily_summary', 'xc_root', '日报汇总', '/xc/dailySummary', 'demo/xc/dailySummary/index', 'xc_daily_summary', NULL, '0', NULL, '0', 3, '0', 'bar-chart', '1', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

-- 商品管理权限配置
INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_goods_list', 'xc_goods', '商品列表', NULL, NULL, NULL, NULL, '2', 'xc:xcGoods:list', '0', 1, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_goods_add', 'xc_goods', '商品新增', NULL, NULL, NULL, NULL, '2', 'xc:xcGoods:add', '0', 2, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_goods_edit', 'xc_goods', '商品编辑', NULL, NULL, NULL, NULL, '2', 'xc:xcGoods:edit', '0', 3, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_goods_delete', 'xc_goods', '商品删除', NULL, NULL, NULL, NULL, '2', 'xc:xcGoods:delete', '0', 4, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_goods_export', 'xc_goods', '商品导出', NULL, NULL, NULL, NULL, '2', 'xc:xcGoods:exportXls', '0', 5, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_goods_import', 'xc_goods', '商品导入', NULL, NULL, NULL, NULL, '2', 'xc:xcGoods:importExcel', '0', 6, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

-- 销售记录权限配置
INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_sales_list', 'xc_sales', '销售记录列表', NULL, NULL, NULL, NULL, '2', 'xc:xcSales:list', '0', 1, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_sales_add', 'xc_sales', '销售记录新增', NULL, NULL, NULL, NULL, '2', 'xc:xcSales:add', '0', 2, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_sales_edit', 'xc_sales', '销售记录编辑', NULL, NULL, NULL, NULL, '2', 'xc:xcSales:edit', '0', 3, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_sales_delete', 'xc_sales', '销售记录删除', NULL, NULL, NULL, NULL, '2', 'xc:xcSales:delete', '0', 4, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_sales_export', 'xc_sales', '销售记录导出', NULL, NULL, NULL, NULL, '2', 'xc:xcSales:exportXls', '0', 5, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_sales_import', 'xc_sales', '销售记录导入', NULL, NULL, NULL, NULL, '2', 'xc:xcSales:importExcel', '0', 6, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

-- 日报汇总权限配置
INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_daily_summary_list', 'xc_daily_summary', '日报汇总列表', NULL, NULL, NULL, NULL, '2', 'xc:xcDailySummary:list', '0', 1, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_daily_summary_add', 'xc_daily_summary', '日报汇总新增', NULL, NULL, NULL, NULL, '2', 'xc:xcDailySummary:add', '0', 2, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_daily_summary_edit', 'xc_daily_summary', '日报汇总编辑', NULL, NULL, NULL, NULL, '2', 'xc:xcDailySummary:edit', '0', 3, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_daily_summary_delete', 'xc_daily_summary', '日报汇总删除', NULL, NULL, NULL, NULL, '2', 'xc:xcDailySummary:delete', '0', 4, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_daily_summary_export', 'xc_daily_summary', '日报汇总导出', NULL, NULL, NULL, NULL, '2', 'xc:xcDailySummary:exportXls', '0', 5, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_daily_summary_import', 'xc_daily_summary', '日报汇总导入', NULL, NULL, NULL, NULL, '2', 'xc:xcDailySummary:importExcel', '0', 6, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_permission (id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) VALUES
('xc_daily_summary_generate', 'xc_daily_summary', '生成日报', NULL, NULL, NULL, NULL, '2', 'xc:xcDailySummary:generate', '0', 7, '0', NULL, '0', '1', '0', '0', '0', '1', '0', '0', 'admin', NOW(), 'admin', NOW(), '0');

-- 数据字典配置
-- 支付方式字典
INSERT INTO sys_dict (id, dict_name, dict_code, description, del_flag, create_by, create_time, update_by, update_time, type) VALUES
('payment_method_dict', '支付方式', 'payment_method', '支付方式字典', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('payment_cash', 'payment_method_dict', '现金', 'cash', '现金支付', 1, '1', 'admin', '管理员', NOW(), 'admin', NOW());

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('payment_wechat', 'payment_method_dict', '微信', 'wechat', '微信支付', 2, '1', 'admin', '管理员', NOW(), 'admin', NOW());

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('payment_alipay', 'payment_method_dict', '支付宝', 'alipay', '支付宝支付', 3, '1', 'admin', '管理员', NOW(), 'admin', NOW());

-- 商品状态字典
INSERT INTO sys_dict (id, dict_name, dict_code, description, del_flag, create_by, create_time, update_by, update_time, type) VALUES
('goods_status_dict', '商品状态', 'goods_status', '商品状态字典', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('goods_status_active', 'goods_status_dict', '启用', '1', '商品启用', 1, '1', 'admin', '管理员', NOW(), 'admin', NOW());

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('goods_status_inactive', 'goods_status_dict', '禁用', '0', '商品禁用', 2, '1', 'admin', '管理员', NOW(), 'admin', NOW());

-- 商品分类字典
INSERT INTO sys_dict (id, dict_name, dict_code, description, del_flag, create_by, create_time, update_by, update_time, type) VALUES
('goods_category_dict', '商品分类', 'goods_category', '商品分类字典', '0', 'admin', NOW(), 'admin', NOW(), '0');

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('category_food', 'goods_category_dict', '食品', 'food', '食品类', 1, '1', 'admin', '管理员', NOW(), 'admin', NOW());

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('category_drink', 'goods_category_dict', '饮料', 'drink', '饮料类', 2, '1', 'admin', '管理员', NOW(), 'admin', NOW());

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('category_daily', 'goods_category_dict', '日用品', 'daily', '日用品类', 3, '1', 'admin', '管理员', NOW(), 'admin', NOW());

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('category_snack', 'goods_category_dict', '零食', 'snack', '零食类', 4, '1', 'admin', '管理员', NOW(), 'admin', NOW());

INSERT INTO sys_dict_item (id, dict_id, item_text, item_value, description, sort_order, status, create_by, create_by_name, create_time, update_by, update_time) VALUES
('category_other', 'goods_category_dict', '其他', 'other', '其他类', 5, '1', 'admin', '管理员', NOW(), 'admin', NOW());