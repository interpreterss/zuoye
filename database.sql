-- =============================================
-- 学生管理系统数据库初始化脚本
-- =============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS student_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE student_management;

-- 创建学生表
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '学生ID，主键自增',
  `name` VARCHAR(50) NOT NULL COMMENT '学生姓名',
  `age` INT NOT NULL COMMENT '学生年龄',
  `gender` VARCHAR(10) NOT NULL COMMENT '学生性别',
  `grade` VARCHAR(20) NOT NULL COMMENT '学生年级',
  `major` VARCHAR(50) DEFAULT NULL COMMENT '学生专业',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  `email` VARCHAR(50) DEFAULT NULL COMMENT '电子邮箱',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生信息表';

-- 插入一些测试数据
INSERT INTO `student` (`name`, `age`, `gender`, `grade`, `major`, `phone`, `email`) VALUES
('张三', 20, '男', '大二', '计算机科学与技术', '13800138001', 'zhangsan@example.com'),
('李四', 21, '女', '大三', '软件工程', '13800138002', 'lisi@example.com'),
('王五', 19, '男', '大一', '数据科学与大数据技术', '13800138003', 'wangwu@example.com'),
('赵六', 22, '女', '大四', '人工智能', '13800138004', 'zhaoliu@example.com'),
('孙七', 20, '男', '大二', '网络工程', '13800138005', 'sunqi@example.com');
