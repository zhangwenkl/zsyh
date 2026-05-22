CREATE DATABASE IF NOT EXISTS restaurant DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE restaurant;

CREATE TABLE t_menu_category (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL COMMENT '分类名称',
    sort_order INT DEFAULT 0 COMMENT '排序',
    status TINYINT DEFAULT 1 COMMENT '1启用 0禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '菜品分类';

CREATE TABLE t_menu_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    category_id BIGINT NOT NULL COMMENT '分类ID',
    name VARCHAR(100) NOT NULL COMMENT '菜品名称',
    code VARCHAR(50) COMMENT '菜品编码',
    price DECIMAL(10,2) NOT NULL COMMENT '售价',
    cost DECIMAL(10,2) COMMENT '成本价',
    unit VARCHAR(20) DEFAULT '份' COMMENT '单位',
    image VARCHAR(255) COMMENT '图片',
    description VARCHAR(500) COMMENT '描述',
    sort_order INT DEFAULT 0 COMMENT '排序',
    status TINYINT DEFAULT 1 COMMENT '1在售 0停售',
    is_recommend TINYINT DEFAULT 0 COMMENT '1推荐 0非推荐',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '菜品';

CREATE TABLE t_table_info (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    table_no VARCHAR(20) NOT NULL COMMENT '桌号',
    area VARCHAR(50) COMMENT '区域',
    seat_count INT DEFAULT 4 COMMENT '座位数',
    status TINYINT DEFAULT 0 COMMENT '0空闲 1使用中 2预留',
    current_order_id BIGINT COMMENT '当前订单ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '桌台';

CREATE TABLE t_order (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_no VARCHAR(30) NOT NULL COMMENT '订单号',
    table_id BIGINT COMMENT '桌台ID',
    member_id BIGINT COMMENT '会员ID',
    staff_id BIGINT COMMENT '服务员ID',
    total_amount DECIMAL(10,2) DEFAULT 0 COMMENT '总金额',
    discount_amount DECIMAL(10,2) DEFAULT 0 COMMENT '优惠金额',
    actual_amount DECIMAL(10,2) DEFAULT 0 COMMENT '实收金额',
    order_status TINYINT DEFAULT 0 COMMENT '0待支付 1已支付 2已完成 3已取消',
    pay_status TINYINT DEFAULT 0 COMMENT '0未付 1已付',
    pay_method VARCHAR(20) COMMENT '支付方式',
    remark VARCHAR(500) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '订单';

CREATE TABLE t_order_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL COMMENT '订单ID',
    menu_item_id BIGINT NOT NULL COMMENT '菜品ID',
    item_name VARCHAR(100) COMMENT '菜品名称',
    price DECIMAL(10,2) COMMENT '单价',
    cost DECIMAL(10,2) COMMENT '成本',
    quantity INT DEFAULT 1 COMMENT '数量',
    subtotal DECIMAL(10,2) COMMENT '小计',
    remark VARCHAR(200) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) COMMENT '订单明细';

CREATE TABLE t_member (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) COMMENT '姓名',
    phone VARCHAR(20) NOT NULL COMMENT '手机号',
    level INT DEFAULT 1 COMMENT '等级',
    balance DECIMAL(10,2) DEFAULT 0 COMMENT '余额',
    points INT DEFAULT 0 COMMENT '积分',
    total_spent DECIMAL(10,2) DEFAULT 0 COMMENT '累计消费',
    status TINYINT DEFAULT 1 COMMENT '1正常 0禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '会员';

CREATE TABLE t_staff (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(200) NOT NULL COMMENT '密码',
    name VARCHAR(50) COMMENT '姓名',
    phone VARCHAR(20) COMMENT '手机号',
    role VARCHAR(30) DEFAULT 'STAFF' COMMENT '角色',
    status TINYINT DEFAULT 1 COMMENT '1正常 0禁用',
    last_login_time DATETIME COMMENT '最后登录时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '员工';

CREATE TABLE t_inventory (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    material_name VARCHAR(100) NOT NULL COMMENT '食材名称',
    unit VARCHAR(20) COMMENT '单位',
    quantity DECIMAL(10,2) DEFAULT 0 COMMENT '库存量',
    min_quantity DECIMAL(10,2) DEFAULT 0 COMMENT '最低库存量',
    unit_price DECIMAL(10,2) DEFAULT 0 COMMENT '单价',
    supplier_id BIGINT COMMENT '供应商ID',
    status TINYINT DEFAULT 1 COMMENT '1正常 0禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '库存';

CREATE TABLE t_inventory_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    inventory_id BIGINT NOT NULL COMMENT '库存ID',
    type TINYINT NOT NULL COMMENT '1入库 2出库',
    quantity DECIMAL(10,2) NOT NULL COMMENT '数量',
    unit_price DECIMAL(10,2) COMMENT '单价',
    total_amount DECIMAL(10,2) COMMENT '总金额',
    remark VARCHAR(200) COMMENT '备注',
    operator_id BIGINT COMMENT '操作人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) COMMENT '库存出入库记录';

CREATE TABLE t_supplier (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '供应商名称',
    contact_person VARCHAR(50) COMMENT '联系人',
    phone VARCHAR(20) COMMENT '电话',
    address VARCHAR(255) COMMENT '地址',
    status TINYINT DEFAULT 1 COMMENT '1正常 0禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '供应商';

CREATE TABLE t_cost_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    category VARCHAR(50) NOT NULL COMMENT '费用类别',
    amount DECIMAL(10,2) NOT NULL COMMENT '金额',
    description VARCHAR(200) COMMENT '描述',
    operator_id BIGINT COMMENT '操作人ID',
    cost_date DATE NOT NULL COMMENT '费用日期',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) COMMENT '成本记录';

CREATE TABLE t_reconciliation (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    period VARCHAR(20) NOT NULL COMMENT '对账周期',
    total_revenue DECIMAL(10,2) DEFAULT 0 COMMENT '总收入',
    total_cost DECIMAL(10,2) DEFAULT 0 COMMENT '总成本',
    total_expense DECIMAL(10,2) DEFAULT 0 COMMENT '总费用',
    net_profit DECIMAL(10,2) DEFAULT 0 COMMENT '净利润',
    status TINYINT DEFAULT 0 COMMENT '0待审核 1已审核',
    operator_id BIGINT COMMENT '操作人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '对账';

CREATE TABLE t_promotion (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '活动名称',
    type TINYINT NOT NULL COMMENT '1折扣 2满减 3优惠券',
    discount_value DECIMAL(10,2) COMMENT '优惠值',
    min_amount DECIMAL(10,2) COMMENT '最低消费',
    start_time VARCHAR(20) COMMENT '开始时间',
    end_time VARCHAR(20) COMMENT '结束时间',
    status TINYINT DEFAULT 1 COMMENT '1启用 0禁用',
    description VARCHAR(500) COMMENT '描述',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '促销活动';

CREATE TABLE t_daily_report (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    report_date VARCHAR(20) NOT NULL COMMENT '报表日期',
    order_count INT DEFAULT 0 COMMENT '订单数',
    total_revenue DECIMAL(10,2) DEFAULT 0 COMMENT '总收入',
    total_cost DECIMAL(10,2) DEFAULT 0 COMMENT '总成本',
    total_expense DECIMAL(10,2) DEFAULT 0 COMMENT '总费用',
    gross_profit DECIMAL(10,2) DEFAULT 0 COMMENT '毛利润',
    net_profit DECIMAL(10,2) DEFAULT 0 COMMENT '净利润',
    customer_count INT DEFAULT 0 COMMENT '客流量',
    avg_per_customer DECIMAL(10,2) DEFAULT 0 COMMENT '人均消费',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) COMMENT '日报表';

INSERT INTO t_staff (username, password, name, phone, role, status) VALUES ('admin', '$2a$10$N.zmdr9k7uOCQs37oPUI6uQ9lh3wEZ1s3tKq3n8yB2xQG5wJ1uOSe', '管理员', '13800000000', 'ADMIN', 1);
