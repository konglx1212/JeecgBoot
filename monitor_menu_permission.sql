-- 监控菜单及权限配置SQL脚本
-- 适用于JeecgBoot项目，自动配置所有监控相关菜单和权限

-- 1. 监控中心一级菜单
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100000', '', '监控中心', '/monitor', 'layouts/default/index', 1, '', '/monitor/bizMonitor/dashboard', 0, NULL, '0', 100.00, 0, 'ant-design:monitor-outlined', 0, 0, 0, 0, '系统监控和业务监控中心', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

-- 2. 业务监控子菜单
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100001', '100000', '实时业务看板', '/monitor/bizMonitor/dashboard', 'monitor/bizMonitor/Dashboard', 1, '', NULL, 1, 'monitor:bizMonitor:dashboard', '0', 1.00, 0, 'ant-design:dashboard-outlined', 1, 0, 0, 0, '实时业务数据监控看板', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100002', '100000', '预警规则配置', '/monitor/alertRule', 'monitor/bizMonitor/AlertRule', 1, '', NULL, 1, 'monitor:alertRule:manage', '0', 2.00, 0, 'ant-design:warning-outlined', 1, 0, 0, 0, '业务预警规则配置', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

-- 3. 系统监控子菜单
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100003', '100000', '服务器监控', '/monitor/server', 'monitor/server/index', 1, '', NULL, 1, 'monitor:server:list', '0', 3.00, 0, 'ant-design:cloud-server-outlined', 1, 0, 0, 0, '服务器性能监控', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100004', '100000', '数据源监控', '/monitor/datasource', 'monitor/datasource/index', 1, '', NULL, 1, 'monitor:datasource:list', '0', 4.00, 0, 'ant-design:database-outlined', 1, 0, 0, 0, '数据库连接池监控', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100005', '100000', 'Redis监控', '/monitor/redis', 'monitor/redis/index', 1, '', NULL, 1, 'monitor:redis:list', '0', 5.00, 0, 'ant-design:cluster-outlined', 1, 0, 0, 0, 'Redis缓存监控', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100006', '100000', '磁盘监控', '/monitor/disk', 'monitor/disk/DiskInfo', 1, '', NULL, 1, 'monitor:disk:list', '0', 6.00, 0, 'ant-design:hdd-outlined', 1, 0, 0, 0, '磁盘使用情况监控', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

-- 4. 日志监控子菜单
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100007', '100000', '系统日志', '/monitor/log', 'monitor/log/index', 1, '', NULL, 1, 'monitor:log:list', '0', 7.00, 0, 'ant-design:file-text-outlined', 1, 0, 0, 0, '系统操作日志', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100008', '100000', '数据日志', '/monitor/datalog', 'monitor/datalog/index', 1, '', NULL, 1, 'monitor:datalog:list', '0', 8.00, 0, 'ant-design:history-outlined', 1, 0, 0, 0, '数据变更日志', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100009', '100000', '链路追踪', '/monitor/trace', 'monitor/trace/index', 1, '', NULL, 1, 'monitor:trace:list', '0', 9.00, 0, 'ant-design:api-outlined', 1, 0, 0, 0, '接口调用链路追踪', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

-- 5. 任务和消息监控子菜单
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100010', '100000', '定时任务', '/monitor/quartz', 'monitor/quartz/index', 1, '', NULL, 1, 'monitor:quartz:list', '0', 10.00, 0, 'ant-design:clock-circle-outlined', 1, 0, 0, 0, 'Quartz定时任务监控', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100011', '100000', '消息中心', '/monitor/mynews', 'monitor/mynews/index', 1, '', NULL, 1, 'monitor:mynews:list', '0', 11.00, 0, 'ant-design:notification-outlined', 1, 0, 0, 0, '系统消息通知', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100012', '100000', '路由监控', '/monitor/route', 'monitor/route/index', 1, '', NULL, 1, 'monitor:route:list', '0', 12.00, 0, 'ant-design:swap-outlined', 1, 0, 0, 0, '动态路由监控', 'admin', NOW(), 'admin', NOW(), 0, 0, NULL, 0);

-- 6. 按钮权限配置
-- 业务监控按钮权限
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100101', '100001', '查看业务数据', NULL, NULL, 0, NULL, NULL, 2, 'monitor:bizMonitor:view', '1', NULL, 0, NULL, 1, 0, 0, 0, '查看业务监控数据权限', 'admin', NOW(), 'admin', NOW(), 0, 0, '1', 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100102', '100002', '预警规则编辑', NULL, NULL, 0, NULL, NULL, 2, 'monitor:alertRule:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, '编辑预警规则权限', 'admin', NOW(), 'admin', NOW(), 0, 0, '1', 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100103', '100002', '预警规则删除', NULL, NULL, 0, NULL, NULL, 2, 'monitor:alertRule:delete', '1', NULL, 0, NULL, 1, 0, 0, 0, '删除预警规则权限', 'admin', NOW(), 'admin', NOW(), 0, 0, '1', 0);

-- 服务器监控按钮权限
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100104', '100003', '服务器信息查看', NULL, NULL, 0, NULL, NULL, 2, 'monitor:server:view', '1', NULL, 0, NULL, 1, 0, 0, 0, '查看服务器信息权限', 'admin', NOW(), 'admin', NOW(), 0, 0, '1', 0);

-- Redis监控按钮权限
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100105', '100005', 'Redis数据操作', NULL, NULL, 0, NULL, NULL, 2, 'monitor:redis:operate', '1', NULL, 0, NULL, 1, 0, 0, 0, 'Redis数据操作权限', 'admin', NOW(), 'admin', NOW(), 0, 0, '1', 0);

-- 定时任务按钮权限
INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100106', '100010', '定时任务编辑', NULL, NULL, 0, NULL, NULL, 2, 'monitor:quartz:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, '编辑定时任务权限', 'admin', NOW(), 'admin', NOW(), 0, 0, '1', 0);

INSERT INTO `sys_permission` (`id`, `parent_id`, `name`, `url`, `component`, `is_route`, `component_name`, `redirect`, `menu_type`, `perms`, `perms_type`, `sort_no`, `always_show`, `icon`, `is_leaf`, `keep_alive`, `hidden`, `hide_tab`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `del_flag`, `rule_flag`, `status`, `internal_or_external`) 
VALUES ('100107', '100010', '定时任务执行', NULL, NULL, 0, NULL, NULL, 2, 'monitor:quartz:execute', '1', NULL, 0, NULL, 1, 0, 0, 0, '执行定时任务权限', 'admin', NOW(), 'admin', NOW(), 0, 0, '1', 0);

-- 将所有监控权限分配给管理员角色（假设管理员角色ID为1）
-- 请根据实际角色ID修改
INSERT INTO `sys_role_permission` (`role_id`, `permission_id`) VALUES 
('1', '100000'),
('1', '100001'),
('1', '100002'),
('1', '100003'),
('1', '100004'),
('1', '100005'),
('1', '100006'),
('1', '100007'),
('1', '100008'),
('1', '100009'),
('1', '100010'),
('1', '100011'),
('1', '100012'),
('1', '100101'),
('1', '100102'),
('1', '100103'),
('1', '100104'),
('1', '100105'),
('1', '100106'),
('1', '100107');

SELECT '监控菜单及权限配置完成！' AS result;