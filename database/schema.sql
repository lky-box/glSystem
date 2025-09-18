-- 创建数据库
CREATE DATABASE IF NOT EXISTS user_management 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_unicode_ci;

USE user_management;

-- 创建用户表
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '手机号',
    real_name VARCHAR(50) COMMENT '真实姓名',
    age INT COMMENT '年龄',
    gender ENUM('男', '女', '其他') COMMENT '性别',
    address VARCHAR(255) COMMENT '地址',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_status (status),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 插入测试数据
INSERT INTO users (username, password, email, phone, real_name, age, gender, address, status) VALUES
('admin', 'admin123', 'admin@example.com', '13800138000', '管理员', 30, '男', '北京市朝阳区', 1),
('zhangsan', '123456', 'zhangsan@example.com', '13800138001', '张三', 25, '男', '上海市浦东新区', 1),
('lisi', '123456', 'lisi@example.com', '13800138002', '李四', 28, '女', '广州市天河区', 1),
('wangwu', '123456', 'wangwu@example.com', '13800138003', '王五', 32, '男', '深圳市南山区', 0),
('zhaoliu', '123456', 'zhaoliu@example.com', '13800138004', '赵六', 26, '女', '杭州市西湖区', 1);
