-- 创建数据库
CREATE DATABASE IF NOT EXISTS drug_management;
USE drug_management;

-- 分类表
CREATE TABLE category (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    descp VARCHAR(500)
);

-- 药品表
CREATE TABLE drug (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    descp VARCHAR(500),
    photoUrl VARCHAR(500),
    manufacturer VARCHAR(200),      -- 生产厂家
    price DOUBLE,                   -- 单价
    stock INT,                      -- 库存
    specification VARCHAR(200),     -- 规格
    usage_method VARCHAR(500),      -- 用法用量
    production_date DATE,           -- 生产日期
    expire_date DATE,               -- 有效期至
    cat_id INT,                     -- 分类ID
    FOREIGN KEY (cat_id) REFERENCES category(id) ON DELETE SET NULL
);

-- 用户表
CREATE TABLE t_user (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(200) NOT NULL,
    password VARCHAR(200) NOT NULL,
    active INT(1) DEFAULT 1
);

-- 角色表
CREATE TABLE t_role (
    id INT AUTO_INCREMENT PRIMARY KEY,
    role VARCHAR(200)
);

-- 用户角色关联表
CREATE TABLE t_user_role (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    role_id INT,
    FOREIGN KEY (user_id) REFERENCES t_user(id),
    FOREIGN KEY (role_id) REFERENCES t_role(id)
);

-- 插入初始化数据
INSERT INTO category(name, descp) VALUES 
('处方药', '需医生处方购买的药品'),
('非处方药', '可直接在药店购买的药品'),
('中药', '传统中药材'),
('西药', '化学合成药品'),
('医疗器械', '医疗设备及用品');

-- 插入药品数据
INSERT INTO drug (name, descp, photoUrl, manufacturer, price, stock, specification, 
                 usage_method, production_date, expire_date, cat_id) VALUES
('阿莫西林胶囊', '抗生素类药品，用于治疗细菌感染', '/photo/001.jpg', '华北制药', 25.50, 100, 
 '0.25g*24粒', '口服，一次2粒，一日3次', '2023-06-01', '2025-06-01', 1),
('板蓝根颗粒', '清热解毒，凉血利咽', '/photo/002.jpg', '白云山', 15.80, 200, 
 '10g*20袋', '冲服，一次1-2袋，一日3次', '2023-08-15', '2025-08-15', 3),
('维生素C片', '补充维生素C，增强免疫力', '/photo/003.jpg', '康恩贝', 30.00, 150, 
 '100mg*60片', '口服，一次1片，一日1次', '2023-10-10', '2025-10-10', 2),
('布洛芬缓释胶囊', '解热镇痛，抗炎', '/photo/004.jpg', '中美史克', 18.90, 80, 
 '0.3g*20粒', '口服，一次1粒，一日2次', '2023-09-01', '2025-09-01', 2),
('藿香正气水', '解表化湿，理气和中', '/photo/005.jpg', '同仁堂', 12.50, 300, 
 '10ml*10支', '口服，一次5-10ml，一日2次', '2023-11-01', '2025-11-01', 3);

-- 插入用户数据
INSERT INTO t_user(username, password) VALUES 
('admin', '123456'),
('doctor', 'doctor123'),
('pharmacist', 'pharma123');

-- 插入角色数据
INSERT INTO t_role(role) VALUES 
('ROLE_admin'),
('ROLE_doctor'),
('ROLE_pharmacist');

-- 分配用户角色
INSERT INTO t_user_role(user_id, role_id) VALUES 
(1, 1),  -- admin 有管理员角色
(2, 2),  -- doctor 有医生角色
(3, 3);  -- pharmacist 有药剂师角色