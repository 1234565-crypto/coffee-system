# Coffee System 咖啡点单系统

一个基于 **Spring Boot + MySQL + Redis + MyBatis Plus + Uni-app + Vue3 + Element Plus** 开发的咖啡点单系统。

## 项目架构

```
coffee-system/
├── coffee-admin/          # Vue3 管理后台
├── coffee-api/            # SpringBoot 接口
├── coffee-common/         # 公共模块
├── coffee-framework/      # 框架模块
├── coffee-system/         # 业务模块
├── sql/
│   └── coffee.sql         # 数据库脚本
└── uni-coffee/            # Uni-app 客户端
```

## 技术栈

### 后端
- Java 17
- Spring Boot 3.2.x
- Spring Security
- JWT
- MyBatis Plus 3.5.x
- MySQL 8
- Redis
- Knife4j (API文档)

### 管理后台
- Vue 3
- Vite 5
- Element Plus
- Pinia
- Axios
- ECharts

### 客户端
- Uni-app
- Vue 3
- Pinia

## 快速开始

### 1. 数据库准备

```bash
# 创建数据库并导入数据
mysql -u root -p < sql/coffee.sql
```

### 2. 修改配置

编辑 `coffee-api/src/main/resources/application-dev.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/coffee
    username: root
    password: 123456
  data:
    redis:
      host: localhost
      port: 6379
```

### 3. 启动后端

```bash
cd coffee-api
mvn clean install
# 运行 CoffeeApplication.java
```

启动成功后访问：
- 接口文档：http://localhost:8080/doc.html

### 4. 启动管理后台

```bash
cd coffee-admin
npm install
npm run dev
```

访问：http://localhost:5173

### 5. 启动客户端

使用 HBuilderX 打开 `uni-coffee` 目录：

```
运行 -> 微信开发者工具
或
运行 -> H5
```

## 登录账号

### 管理后台
- 用户名：admin
- 密码：123456

## 功能模块

### 客户端
- 首页（轮播图、公告、推荐商品）
- 点单（分类浏览、商品详情）
- 购物车
- 订单（下单、订单列表、订单详情）
- 我的（个人信息、会员码、积分、优惠券、收藏）

### 管理后台
- 首页仪表盘（数据统计、图表）
- 商品管理
- 分类管理
- 订单管理
- 用户管理
- 门店管理
- 优惠券管理
- 轮播图管理
- 公告管理
- 管理员管理

## API 接口

### 认证接口
- `POST /login` - 用户登录
- `POST /admin/login` - 管理员登录
- `POST /register` - 用户注册

### 商品接口
- `GET /category/list` - 分类列表
- `GET /product/list` - 商品列表
- `GET /product/detail/{id}` - 商品详情

### 购物车接口
- `POST /cart/add` - 添加购物车
- `GET /cart/list` - 购物车列表

### 订单接口
- `POST /order/create` - 创建订单
- `GET /order/list` - 订单列表

## 目录说明

```
coffee-admin/
├── src/
│   ├── api/              # 接口请求
│   ├── assets/           # 静态资源
│   ├── layout/           # 布局组件
│   ├── router/           # 路由配置
│   ├── stores/           # Pinia状态管理
│   ├── styles/           # 全局样式
│   ├── utils/            # 工具函数
│   └── views/            # 页面组件

coffee-api/
├── src/main/java/com/coffee/
│   ├── api/controller/   # 控制器
│   ├── common/           # 公共模块
│   ├── framework/        # 框架配置
│   └── system/           # 业务模块

uni-coffee/
├── pages/                # 页面
├── api/                  # 接口请求
├── config/               # 配置
├── store/                # 状态管理
└── utils/                # 工具函数
```

## 开发规范

- RESTful API 设计
- JWT 身份认证
- RBAC 权限控制
- 统一响应结构
- 全局异常处理
- 参数校验
- 操作日志

## License

MIT License