# 用户管理系统

一个基于SSM（Spring + SpringMVC + MyBatis）+ Vue + MySQL的完整用户管理系统。

## 项目简介

这是一个现代化的用户管理系统，采用前后端分离架构，提供完整的用户管理功能，包括用户增删改查、登录认证、数据统计等功能。

## 技术栈

### 后端技术
- **Spring 5.3.21** - 核心框架
- **SpringMVC** - Web层框架
- **MyBatis 3.5.10** - 持久层框架
- **MySQL 8.0** - 数据库
- **Druid 1.2.11** - 数据库连接池
- **Jackson** - JSON处理
- **Maven** - 项目管理工具

### 前端技术
- **Vue 2.6.14** - 前端框架
- **Vue Router** - 路由管理
- **Vuex** - 状态管理
- **Element UI** - UI组件库
- **Axios** - HTTP客户端
- **ECharts** - 数据可视化

## 功能特性

### 核心功能
- ✅ 用户登录认证
- ✅ 用户信息管理（增删改查）
- ✅ 用户状态管理（启用/禁用）
- ✅ 批量操作支持
- ✅ 条件搜索和分页
- ✅ 数据统计和可视化
- ✅ 响应式设计

### 技术特性
- 🔒 前后端分离架构
- 🔒 RESTful API设计
- 🔒 统一异常处理
- 🔒 跨域支持
- 🔒 数据验证
- 🔒 事务管理
- 🔒 单元测试

## 项目结构

```
user-management-system/
├── src/main/java/com/example/
│   ├── controller/          # 控制器层
│   │   └── UserController.java
│   ├── service/            # 服务层
│   │   ├── UserService.java
│   │   └── impl/
│   │       └── UserServiceImpl.java
│   ├── mapper/             # 数据访问层
│   │   └── UserMapper.java
│   ├── entity/             # 实体类
│   │   └── User.java
│   ├── common/             # 公共类
│   │   └── Result.java
│   └── filter/              # 过滤器
│       └── CorsFilter.java
├── src/main/resources/
│   ├── spring/             # Spring配置
│   │   ├── applicationContext.xml
│   │   └── spring-mvc.xml
│   └── mapper/              # MyBatis映射文件
│       └── UserMapper.xml
├── src/main/webapp/
│   └── WEB-INF/
│       └── web.xml
├── src/test/java/           # 测试代码
├── frontend/               # 前端项目
│   ├── src/
│   │   ├── views/          # 页面组件
│   │   ├── router/         # 路由配置
│   │   ├── store/          # 状态管理
│   │   └── main.js
│   ├── package.json
│   └── vue.config.js
├── database/               # 数据库脚本
│   └── schema.sql
├── pom.xml                 # Maven配置
└── README.md
```

## 快速开始

### 环境要求

- JDK 8+
- Maven 3.6+
- MySQL 8.0+
- Node.js 14+
- npm 6+

### 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE user_management 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_unicode_ci;
```

2. 执行数据库脚本：
```bash
mysql -u root -p user_management < database/schema.sql
```

3. 修改数据库连接配置（`src/main/resources/spring/applicationContext.xml`）：
```xml
<property name="url" value="jdbc:mysql://localhost:3306/user_management?useUnicode=true&amp;characterEncoding=utf8&amp;useSSL=false&amp;serverTimezone=Asia/Shanghai"/>
<property name="username" value="root"/>
<property name="password" value="your_password"/>
```

### 后端启动

1. 编译项目：
```bash
mvn clean compile
```

2. 运行测试：
```bash
mvn test
```

3. 打包项目：
```bash
mvn clean package
```

4. 部署到Tomcat服务器

### 前端启动

1. 进入前端目录：
```bash
cd frontend
```

2. 安装依赖：
```bash
npm install
```

3. 启动开发服务器：
```bash
npm run serve
```

4. 访问应用：http://localhost:8080

## API文档

### 用户管理接口

#### 获取用户列表
- **URL**: `/api/users`
- **方法**: GET
- **响应**: 用户列表

#### 分页获取用户
- **URL**: `/api/users/page`
- **方法**: GET
- **参数**: 
  - `pageNum`: 页码（默认1）
  - `pageSize`: 每页大小（默认10）

#### 根据ID获取用户
- **URL**: `/api/users/{id}`
- **方法**: GET

#### 添加用户
- **URL**: `/api/users`
- **方法**: POST
- **请求体**: 用户信息JSON

#### 更新用户
- **URL**: `/api/users/{id}`
- **方法**: PUT
- **请求体**: 用户信息JSON

#### 删除用户
- **URL**: `/api/users/{id}`
- **方法**: DELETE

#### 批量删除用户
- **URL**: `/api/users/batch`
- **方法**: DELETE
- **请求体**: 用户ID数组

#### 用户登录
- **URL**: `/api/users/login`
- **方法**: POST
- **请求体**: `{"username": "用户名", "password": "密码"}`

## 测试

### 运行单元测试
```bash
mvn test
```

### 运行集成测试
```bash
mvn verify
```

## 部署

### 传统部署

1. 打包后端项目：
```bash
mvn clean package
```

2. 将生成的war包部署到Tomcat服务器

3. 构建前端项目：
```bash
cd frontend
npm run build
```

4. 将前端构建文件部署到Web服务器

### Docker部署

项目包含Docker配置文件，支持容器化部署：

```bash
# 构建镜像
docker build -t user-management .

# 运行容器
docker run -p 8080:8080 user-management
```

## 贡献指南

1. Fork 项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 打开 Pull Request

## 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 联系方式

- 项目链接: (https://github.com/lky-box/glSystem)


## 更新日志

### v1.0.0 (2024-01-01)
- 初始版本发布
- 实现基础用户管理功能
- 添加前后端分离架构
- 完成单元测试覆盖
