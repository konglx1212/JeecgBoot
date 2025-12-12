# 小池商店管理系统

基于JeecgBoot的简易商店管理系统，实现商品管理、销售记录和日报汇总等功能。

## 项目结构

### 后端结构

```
jeecg-module-demo/
└── src/main/java/org/jeecg/modules/demo/xiaochi/
    ├── entity/           # 实体类
    ├── mapper/           # Mapper接口
    ├── service/          # Service接口
    │   └── impl/         # Service实现
    └── controller/       # 控制器
```

### 前端结构

```
jeecgboot-vue3/
└── src/
    ├── api/xiaochi/          # API接口定义
    │   └── model/            # 数据模型
    └── views/demo/xiaochi/   # 页面组件
```

## 核心功能模块

### 1. 商品管理
- 商品信息的增删改查
- 商品名称、销售单价、成本价、商品描述管理
- 支持批量导入导出

### 2. 销售记录
- 快速销售录入（手机友好的操作界面）
- 今日销售记录实时显示
- 历史销售记录查询和删除
- 支持支付方式筛选（微信、现金、支付宝）

### 3. 日报汇总
- 自动生成每日销售汇总
- 展示销售总额、总毛利、销售总数量
- 显示热销商品TOP5
- 支持按日期查询和重新生成汇总

## 数据库表结构

### xc_goods（商品表）
| 字段名 | 类型 | 描述 |
|-------|------|------|
| id | varchar(36) | 主键 |
| goods_name | varchar(255) | 商品名称 |
| price | decimal(10,2) | 销售单价 |
| cost_price | decimal(10,2) | 成本价 |
| description | varchar(500) | 商品描述 |
| create_by | varchar(36) | 创建人 |
| create_time | datetime | 创建时间 |
| update_by | varchar(36) | 更新人 |
| update_time | datetime | 更新时间 |
| sys_org_code | varchar(64) | 所属部门 |

### xc_sales（销售记录表）
| 字段名 | 类型 | 描述 |
|-------|------|------|
| id | varchar(36) | 主键 |
| goods_id | varchar(36) | 商品ID |
| goods_name | varchar(255) | 商品名称 |
| price | decimal(10,2) | 销售单价 |
| cost_price | decimal(10,2) | 成本价 |
| quantity | int(11) | 销售数量 |
| total_amount | decimal(10,2) | 销售总额 |
| profit | decimal(10,2) | 毛利 |
| payment_method | varchar(20) | 支付方式 |
| sale_time | datetime | 销售时间 |
| create_by | varchar(36) | 创建人 |
| create_time | datetime | 创建时间 |
| update_by | varchar(36) | 更新人 |
| update_time | datetime | 更新时间 |
| sys_org_code | varchar(64) | 所属部门 |

### xc_daily_summary（日报汇总表）
| 字段名 | 类型 | 描述 |
|-------|------|------|
| id | varchar(36) | 主键 |
| summary_date | varchar(10) | 汇总日期(YYYY-MM-DD) |
| total_amount | decimal(10,2) | 销售总额 |
| total_profit | decimal(10,2) | 总毛利 |
| total_quantity | int(11) | 销售总数量 |
| top_selling_goods | text | 热销商品(JSON格式) |
| create_by | varchar(36) | 创建人 |
| create_time | datetime | 创建时间 |
| update_by | varchar(36) | 更新人 |
| update_time | datetime | 更新时间 |
| sys_org_code | varchar(64) | 所属部门 |

## 安装与配置

### 1. 创建数据库表
执行项目根目录下的`xiaochi_script.sql`脚本创建所需的数据库表：

```bash
mysql -u root -p < xiaochi_script.sql
```

### 2. 启动后端服务
按照JeecgBoot的标准方式启动后端服务。

### 3. 启动前端服务

```bash
cd jeecgboot-vue3
pnpm install
pnpm run dev
```

## 使用说明

### 1. 商品管理
- 进入「小池商店」->「商品管理」菜单
- 点击「新增」按钮添加商品信息
- 支持编辑、删除、批量导入导出操作

### 2. 销售记录
- 进入「小池商店」->「销售记录」菜单
- 在快速销售区域选择商品、数量和支付方式
- 点击「确认销售」完成销售记录创建
- 下方显示今日销售记录和历史记录查询

### 3. 日报汇总
- 进入「小池商店」->「日报汇总」菜单
- 选择日期查看当日汇总数据
- 点击「生成今日汇总」按钮生成当天的销售汇总
- 支持按日期查询历史汇总记录

## 技术特性

1. **响应式设计**：前端页面支持PC和移动端，特别是销售记录页面针对手机操作做了优化
2. **实时统计**：日报汇总自动计算销售数据和热销商品排行
3. **权限管理**：集成JeecgBoot的权限控制体系
4. **数据安全**：采用标准的数据校验和错误处理
5. **性能优化**：数据库添加适当索引，优化查询性能

## 注意事项

1. 日报汇总数据会在创建销售记录时自动更新
2. 支付方式目前支持：微信(wechat)、现金(cash)、支付宝(alipay)
3. 热销商品统计按照销售数量降序排列，取前5名
4. 系统会自动计算销售总额和毛利（毛利 = 销售总额 - 成本总额）

## 常见问题

1. **日报汇总数据不准确？**
   - 可以使用「重新生成汇总」功能重新计算指定日期的汇总数据

2. **商品信息有误？**
   - 在商品管理页面修改商品信息，但历史销售记录不会自动更新

3. **移动端操作不顺畅？**
   - 确保使用现代浏览器，建议使用Chrome或Safari
   - 销售记录页面已针对移动端进行优化

4. **如何备份数据？**
   - 按照JeecgBoot的数据库备份策略进行定期备份