-- 咖啡点单系统数据库
-- 创建数据库
CREATE DATABASE IF NOT EXISTS coffee DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE coffee;

-- ============================================
-- 用户相关表
-- ============================================

-- 用户表
CREATE TABLE IF NOT EXISTS `sys_user` (
  `id` bigint NOT NULL COMMENT '用户ID',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(200) NOT NULL COMMENT '密码',
  `nickname` varchar(50) DEFAULT NULL COMMENT '昵称',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(500) DEFAULT NULL COMMENT '头像',
  `gender` tinyint DEFAULT 0 COMMENT '性别：0未知 1男 2女',
  `member_id` varchar(50) DEFAULT NULL COMMENT '会员ID',
  `integral` int DEFAULT 0 COMMENT '积分',
  `status` tinyint DEFAULT 0 COMMENT '状态：0正常 1禁用',
  `last_login_time` varchar(30) DEFAULT NULL COMMENT '最后登录时间',
  `last_login_ip` varchar(50) DEFAULT NULL COMMENT '最后登录IP',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  UNIQUE KEY `uk_member_id` (`member_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 管理员表
CREATE TABLE IF NOT EXISTS `sys_admin` (
  `id` bigint NOT NULL COMMENT '管理员ID',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(200) NOT NULL COMMENT '密码',
  `nickname` varchar(50) DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(500) DEFAULT NULL COMMENT '头像',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `status` tinyint DEFAULT 0 COMMENT '状态：0正常 1禁用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员表';

-- 角色表
CREATE TABLE IF NOT EXISTS `sys_role` (
  `id` bigint NOT NULL COMMENT '角色ID',
  `name` varchar(50) NOT NULL COMMENT '角色名称',
  `code` varchar(50) NOT NULL COMMENT '角色标识',
  `sort` int DEFAULT 0 COMMENT '排序',
  `status` tinyint DEFAULT 0 COMMENT '状态：0正常 1禁用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

-- 权限表
CREATE TABLE IF NOT EXISTS `sys_permission` (
  `id` bigint NOT NULL COMMENT '权限ID',
  `name` varchar(50) NOT NULL COMMENT '权限名称',
  `code` varchar(100) NOT NULL COMMENT '权限标识',
  `type` tinyint DEFAULT 1 COMMENT '类型：1菜单 2按钮 3接口',
  `parent_id` bigint DEFAULT 0 COMMENT '父ID',
  `path` varchar(200) DEFAULT NULL COMMENT '路由地址',
  `component` varchar(200) DEFAULT NULL COMMENT '组件路径',
  `icon` varchar(100) DEFAULT NULL COMMENT '图标',
  `sort` int DEFAULT 0 COMMENT '排序',
  `status` tinyint DEFAULT 0 COMMENT '状态：0正常 1禁用',
  `is_visible` tinyint DEFAULT 1 COMMENT '是否可见：0否 1是',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='权限表';

-- 管理员角色关联表
CREATE TABLE IF NOT EXISTS `sys_admin_role` (
  `id` bigint NOT NULL COMMENT 'ID',
  `admin_id` bigint NOT NULL COMMENT '管理员ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_admin_role` (`admin_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员角色关联表';

-- 角色权限关联表
CREATE TABLE IF NOT EXISTS `sys_role_permission` (
  `id` bigint NOT NULL COMMENT 'ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `permission_id` bigint NOT NULL COMMENT '权限ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_permission` (`role_id`, `permission_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色权限关联表';

-- ============================================
-- 商品相关表
-- ============================================

-- 商品分类表
CREATE TABLE IF NOT EXISTS `coffee_category` (
  `id` bigint NOT NULL COMMENT '分类ID',
  `name` varchar(50) NOT NULL COMMENT '分类名称',
  `icon` varchar(500) DEFAULT NULL COMMENT '分类图标',
  `sort` int DEFAULT 0 COMMENT '排序',
  `status` tinyint DEFAULT 0 COMMENT '状态：0显示 1不显示',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品分类表';

-- 商品表
CREATE TABLE IF NOT EXISTS `coffee_product` (
  `id` bigint NOT NULL COMMENT '商品ID',
  `name` varchar(100) NOT NULL COMMENT '商品名称',
  `subtitle` varchar(200) DEFAULT NULL COMMENT '商品副标题',
  `category_id` bigint DEFAULT NULL COMMENT '分类ID',
  `image` varchar(500) DEFAULT NULL COMMENT '商品图片',
  `images` text DEFAULT NULL COMMENT '商品轮播图（JSON数组）',
  `price` decimal(10,2) NOT NULL COMMENT '价格',
  `original_price` decimal(10,2) DEFAULT NULL COMMENT '原价',
  `stock` int DEFAULT 0 COMMENT '库存',
  `sales` int DEFAULT 0 COMMENT '销量',
  `rating` decimal(3,1) DEFAULT 5.0 COMMENT '评分',
  `status` tinyint DEFAULT 0 COMMENT '状态：0上架 1下架',
  `is_recommend` tinyint DEFAULT 0 COMMENT '是否推荐：0否 1是',
  `is_new` tinyint DEFAULT 0 COMMENT '是否新品：0否 1是',
  `sort` int DEFAULT 0 COMMENT '排序',
  `description` text DEFAULT NULL COMMENT '描述',
  `specs` text DEFAULT NULL COMMENT '规格（JSON）',
  `tags` text DEFAULT NULL COMMENT '标签（JSON数组）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  KEY `idx_category_id` (`category_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品表';

-- ============================================
-- 订单相关表
-- ============================================

-- 订单表
CREATE TABLE IF NOT EXISTS `coffee_order` (
  `id` bigint NOT NULL COMMENT '订单ID',
  `order_no` varchar(50) NOT NULL COMMENT '订单号',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `store_id` bigint DEFAULT NULL COMMENT '门店ID',
  `store_name` varchar(100) DEFAULT NULL COMMENT '门店名称',
  `total_amount` decimal(10,2) NOT NULL COMMENT '总金额',
  `discount_amount` decimal(10,2) DEFAULT 0 COMMENT '优惠金额',
  `pay_amount` decimal(10,2) NOT NULL COMMENT '实付金额',
  `use_integral` int DEFAULT 0 COMMENT '使用积分',
  `integral_amount` decimal(10,2) DEFAULT 0 COMMENT '积分抵扣金额',
  `coupon_id` bigint DEFAULT NULL COMMENT '优惠券ID',
  `coupon_amount` decimal(10,2) DEFAULT 0 COMMENT '优惠券抵扣金额',
  `pay_type` tinyint DEFAULT 1 COMMENT '支付方式：1微信支付 2支付宝 3余额',
  `pay_status` tinyint DEFAULT 0 COMMENT '支付状态：0未支付 1已支付 2已退款',
  `status` tinyint DEFAULT 0 COMMENT '订单状态：0待支付 1制作中 2待取餐 3已完成 4已取消',
  `pickup_type` tinyint DEFAULT 1 COMMENT '取餐方式：1自取 2外卖',
  `expect_time` datetime DEFAULT NULL COMMENT '预计取餐时间',
  `pickup_time` datetime DEFAULT NULL COMMENT '实际取餐时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `contact_name` varchar(50) DEFAULT NULL COMMENT '联系人姓名',
  `contact_phone` varchar(20) DEFAULT NULL COMMENT '联系人电话',
  `pickup_code` varchar(10) DEFAULT NULL COMMENT '取餐码',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单表';

-- 订单项表
CREATE TABLE IF NOT EXISTS `coffee_order_item` (
  `id` bigint NOT NULL COMMENT '订单项ID',
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_name` varchar(100) NOT NULL COMMENT '商品名称',
  `product_image` varchar(500) DEFAULT NULL COMMENT '商品图片',
  `spec_name` varchar(100) DEFAULT NULL COMMENT '规格名称',
  `price` decimal(10,2) NOT NULL COMMENT '单价',
  `quantity` int NOT NULL COMMENT '数量',
  `subtotal` decimal(10,2) NOT NULL COMMENT '小计',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单项表';

-- 购物车表
CREATE TABLE IF NOT EXISTS `coffee_cart` (
  `id` bigint NOT NULL COMMENT '购物车ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_name` varchar(100) NOT NULL COMMENT '商品名称',
  `product_image` varchar(500) DEFAULT NULL COMMENT '商品图片',
  `spec_name` varchar(100) DEFAULT NULL COMMENT '规格名称',
  `price` decimal(10,2) NOT NULL COMMENT '单价',
  `quantity` int NOT NULL COMMENT '数量',
  `is_selected` tinyint DEFAULT 1 COMMENT '是否选中：0否 1是',
  `store_id` bigint DEFAULT NULL COMMENT '门店ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='购物车表';

-- ============================================
-- 门店相关表
-- ============================================

-- 门店表
CREATE TABLE IF NOT EXISTS `coffee_store` (
  `id` bigint NOT NULL COMMENT '门店ID',
  `name` varchar(100) NOT NULL COMMENT '门店名称',
  `logo` varchar(500) DEFAULT NULL COMMENT '门店Logo',
  `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `province` varchar(50) DEFAULT NULL COMMENT '省',
  `city` varchar(50) DEFAULT NULL COMMENT '市',
  `district` varchar(50) DEFAULT NULL COMMENT '区',
  `address` varchar(200) DEFAULT NULL COMMENT '详细地址',
  `longitude` double DEFAULT NULL COMMENT '经度',
  `latitude` double DEFAULT NULL COMMENT '纬度',
  `open_time` varchar(20) DEFAULT NULL COMMENT '营业开始时间',
  `close_time` varchar(20) DEFAULT NULL COMMENT '营业结束时间',
  `status` tinyint DEFAULT 0 COMMENT '状态：0营业中 1已关闭',
  `sort` int DEFAULT 0 COMMENT '排序',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='门店表';

-- ============================================
-- 营销相关表
-- ============================================

-- 优惠券表
CREATE TABLE IF NOT EXISTS `coffee_coupon` (
  `id` bigint NOT NULL COMMENT '优惠券ID',
  `name` varchar(100) NOT NULL COMMENT '优惠券名称',
  `type` tinyint NOT NULL COMMENT '类型：1满减 2折扣 3无门槛',
  `value` decimal(10,2) NOT NULL COMMENT '优惠金额/折扣',
  `min_amount` decimal(10,2) DEFAULT 0 COMMENT '最低消费金额',
  `total` int NOT NULL COMMENT '发放数量',
  `used` int DEFAULT 0 COMMENT '已领取数量',
  `limit_per_user` int DEFAULT 1 COMMENT '每人限领数量',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `status` tinyint DEFAULT 1 COMMENT '状态：0未开始 1进行中 2已结束',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='优惠券表';

-- 用户优惠券记录表
CREATE TABLE IF NOT EXISTS `coffee_coupon_record` (
  `id` bigint NOT NULL COMMENT '记录ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `coupon_id` bigint NOT NULL COMMENT '优惠券ID',
  `coupon_name` varchar(100) DEFAULT NULL COMMENT '优惠券名称',
  `status` tinyint DEFAULT 0 COMMENT '状态：0未使用 1已使用 2已过期',
  `use_time` datetime DEFAULT NULL COMMENT '使用时间',
  `order_id` bigint DEFAULT NULL COMMENT '订单ID',
  `expire_time` datetime DEFAULT NULL COMMENT '过期时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户优惠券记录表';

-- 轮播图表
CREATE TABLE IF NOT EXISTS `coffee_banner` (
  `id` bigint NOT NULL COMMENT '轮播图ID',
  `title` varchar(100) DEFAULT NULL COMMENT '标题',
  `image` varchar(500) NOT NULL COMMENT '图片',
  `link_type` tinyint DEFAULT 1 COMMENT '链接类型：1商品 2活动 3外链',
  `link_url` varchar(500) DEFAULT NULL COMMENT '链接地址',
  `sort` int DEFAULT 0 COMMENT '排序',
  `status` tinyint DEFAULT 0 COMMENT '状态：0显示 1不显示',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='轮播图表';

-- 公告表
CREATE TABLE IF NOT EXISTS `coffee_notice` (
  `id` bigint NOT NULL COMMENT '公告ID',
  `title` varchar(100) NOT NULL COMMENT '标题',
  `content` text DEFAULT NULL COMMENT '内容',
  `type` tinyint DEFAULT 1 COMMENT '类型：1系统公告 2活动公告 3订单通知',
  `status` tinyint DEFAULT 0 COMMENT '状态：0草稿 1已发布',
  `sort` int DEFAULT 0 COMMENT '排序',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='公告表';

-- 收藏表
CREATE TABLE IF NOT EXISTS `coffee_favorite` (
  `id` bigint NOT NULL COMMENT '收藏ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_product` (`user_id`, `product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';

-- 意见反馈表
CREATE TABLE IF NOT EXISTS `coffee_feedback` (
  `id` bigint NOT NULL COMMENT '反馈ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `content` text NOT NULL COMMENT '内容',
  `contact` varchar(100) DEFAULT NULL COMMENT '联系方式',
  `images` text DEFAULT NULL COMMENT '图片（JSON数组）',
  `status` tinyint DEFAULT 0 COMMENT '状态：0待处理 1已处理',
  `reply` text DEFAULT NULL COMMENT '回复内容',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='意见反馈表';

-- 积分记录表
CREATE TABLE IF NOT EXISTS `coffee_integral_record` (
  `id` bigint NOT NULL COMMENT '记录ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `change` int NOT NULL COMMENT '积分变化',
  `after_integral` int NOT NULL COMMENT '变化后积分',
  `type` tinyint NOT NULL COMMENT '类型：1消费获得 2签到获得 3活动获得 4消费使用 5过期',
  `description` varchar(200) DEFAULT NULL COMMENT '描述',
  `order_id` bigint DEFAULT NULL COMMENT '订单ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint DEFAULT 0 COMMENT '删除标志：0未删除 1已删除',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='积分记录表';

-- ============================================
-- 初始数据
-- ============================================

-- 插入默认管理员（密码：123456，BCrypt加密）
INSERT INTO `sys_admin` (`id`, `username`, `password`, `nickname`, `status`) VALUES
(1, 'admin', '$2a$10$EqKcp1WFKVQISheBxnOJOeY7MjKqVpHsVz2wPqD1VlQHx7e6Kj9QG', '超级管理员', 0);

-- 插入默认角色
INSERT INTO `sys_role` (`id`, `name`, `code`, `sort`, `status`) VALUES
(1, '超级管理员', 'SUPER_ADMIN', 1, 0),
(2, '运营管理员', 'OPERATION_ADMIN', 2, 0),
(3, '商品管理员', 'PRODUCT_ADMIN', 3, 0),
(4, '订单管理员', 'ORDER_ADMIN', 4, 0),
(5, '门店管理员', 'STORE_ADMIN', 5, 0);

-- 插入默认权限
INSERT INTO `sys_permission` (`id`, `name`, `code`, `type`, `parent_id`, `path`, `component`, `sort`, `status`) VALUES
(1, '商品管理', 'product', 1, 0, '/product', 'Layout', 1, 0),
(2, '商品列表', 'product:list', 1, 1, '/product/list', 'product/list', 1, 0),
(3, '商品新增', 'product:add', 2, 1, NULL, NULL, 2, 0),
(4, '商品编辑', 'product:edit', 2, 1, NULL, NULL, 3, 0),
(5, '商品删除', 'product:delete', 2, 1, NULL, NULL, 4, 0),
(6, '分类管理', 'category', 1, 0, '/category', 'Layout', 2, 0),
(7, '分类列表', 'category:list', 1, 6, '/category/list', 'category/list', 1, 0),
(8, '订单管理', 'order', 1, 0, '/order', 'Layout', 3, 0),
(9, '订单列表', 'order:list', 1, 8, '/order/list', 'order/list', 1, 0),
(10, '用户管理', 'user', 1, 0, '/user', 'Layout', 4, 0),
(11, '用户列表', 'user:list', 1, 10, '/user/list', 'user/list', 1, 0),
(12, '营销管理', 'marketing', 1, 0, '/marketing', 'Layout', 5, 0),
(13, '优惠券管理', 'coupon', 1, 12, '/coupon', 'coupon/list', 1, 0),
(14, '门店管理', 'store', 1, 0, '/store', 'Layout', 6, 0),
(15, '门店列表', 'store:list', 1, 14, '/store/list', 'store/list', 1, 0),
(16, '系统管理', 'system', 1, 0, '/system', 'Layout', 7, 0),
(17, '管理员管理', 'admin', 1, 16, '/admin', 'admin/list', 1, 0),
(18, '角色管理', 'role', 1, 16, '/role', 'role/list', 2, 0),
(19, '权限管理', 'permission', 1, 16, '/permission', 'permission/list', 3, 0);

-- 插入管理员角色关联
INSERT INTO `sys_admin_role` (`id`, `admin_id`, `role_id`) VALUES (1, 1, 1);

-- 插入角色权限关联（超级管理员拥有所有权限）
INSERT INTO `sys_role_permission` (`id`, `role_id`, `permission_id`) VALUES
(1, 1, 1), (2, 1, 2), (3, 1, 3), (4, 1, 4), (5, 1, 5),
(6, 1, 6), (7, 1, 7), (8, 1, 8), (9, 1, 9), (10, 1, 10),
(11, 1, 11), (12, 1, 12), (13, 1, 13), (14, 1, 14), (15, 1, 15),
(16, 1, 16), (17, 1, 17), (18, 1, 18), (19, 1, 19);

-- 插入默认商品分类
INSERT INTO `coffee_category` (`id`, `name`, `sort`, `status`) VALUES
(1, '经典咖啡', 1, 0),
(2, '特调饮品', 2, 0),
(3, '拿铁系列', 3, 0),
(4, '美式系列', 4, 0),
(5, '甜品小食', 5, 0);

-- 插入示例商品
INSERT INTO `coffee_product` (`id`, `name`, `subtitle`, `category_id`, `price`, `original_price`, `stock`, `sales`, `status`, `is_recommend`, `is_new`, `sort`) VALUES
(1, '生椰拿铁', '椰香浓郁，口感丝滑', 3, 36.00, 42.00, 100, 532, 0, 1, 0, 1),
(2, '拿铁', '经典意式咖啡', 3, 32.00, 38.00, 100, 412, 0, 1, 0, 2),
(3, '美式咖啡', '清爽提神', 4, 24.00, 28.00, 100, 398, 0, 1, 0, 3),
(4, '焦糖玛奇朵', '甜蜜焦香', 1, 35.00, 40.00, 100, 286, 0, 1, 0, 4),
(5, '摩卡', '巧克力风味', 1, 38.00, 45.00, 100, 245, 0, 1, 0, 5);

-- 插入示例门店
INSERT INTO `coffee_store` (`id`, `name`, `phone`, `province`, `city`, `district`, `address`, `open_time`, `close_time`, `status`, `sort`) VALUES
(1, '国贸店', '010-12345678', '北京', '北京', '朝阳区', '北京市朝阳区建国门外大街1号', '07:30', '22:00', 0, 1),
(2, '静安寺店', '021-87654321', '上海', '上海', '静安区', '上海市静安区南京西路1000号', '08:00', '22:00', 0, 2),
(3, '天河店', '020-11223344', '广东', '广州', '天河区', '广州市天河区天河路385号', '08:00', '22:00', 0, 3);

-- 插入示例轮播图
INSERT INTO `coffee_banner` (`id`, `title`, `image`, `link_type`, `link_url`, `sort`, `status`) VALUES
(1, '一杯好咖啡', '/static/banner/banner1.jpg', 1, '/pages/product/detail?id=1', 1, 0),
(2, '新品上市', '/static/banner/banner2.jpg', 2, '/pages/activity/new', 2, 0),
(3, '会员日活动', '/static/banner/banner3.jpg', 3, 'https://example.com', 3, 0);

-- 插入示例公告
INSERT INTO `coffee_notice` (`id`, `title`, `content`, `type`, `status`, `sort`) VALUES
(1, '欢迎使用咖啡点单系统', '感谢您使用咖啡点单系统，我们将为您提供更好的服务！', 1, 1, 1),
(2, '会员日活动公告', '每月18日为会员日，全场8折优惠！', 2, 1, 2);