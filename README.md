# 学生管理系统

一个基于 Spring Boot + MyBatis + MySQL + HTML/CSS/JS 的简单学生管理系统（后续功能逐步添加）。

## 项目结构

```
springbootuser/
├── database.sql                          # 数据库初始化脚本
├── pom.xml                               # Maven项目配置文件
├── README.md                             # 项目说明文档
└── src/
    ├── main/
    │   ├── java/com/example/studentmanagement/
    │   │   ├── StudentManagementApplication.java    # 主启动类
    │   │   ├── config/                              # 配置类
    │   │   │   ├── CorsConfig.java                  # 跨域配置
    │   │   │   └── GlobalExceptionHandler.java      # 全局异常处理
    │   │   ├── controller/                          # 控制器层
    │   │   │   └── StudentController.java           # 学生控制器
    │   │   ├── entity/                              # 实体类
    │   │   │   ├── Student.java                     # 学生实体
    │   │   │   └── Result.java                      # 统一响应结果
    │   │   ├── mapper/                              # Mapper接口
    │   │   │   └── StudentMapper.java               # 学生Mapper
    │   │   └── service/                             # 服务层
    │   │       ├── StudentService.java              # 学生服务接口
    │   │       └── impl/
    │   │           └── StudentServiceImpl.java      # 学生服务实现
    │   └── resources/
    │       ├── application.yml                      # 应用配置文件
    │       ├── mapper/
    │       │   └── StudentMapper.xml                # MyBatis映射文件
    │       └── static/                              # 静态资源
    │           ├── index.html                       # 主页面
    │           ├── css/
    │           │   └── style.css                    # 样式文件
    │           └── js/
    │               ├── api.js                       # API接口封装
    │               └── main.js                      # 主逻辑文件
    └── test/
        └── java/                                    # 测试目录
```

## 技术栈

### 后端
- **Spring Boot 2.7.14**: 快速开发框架
- **MyBatis 2.3.1**: 持久层框架
- **MySQL 8.0**: 关系型数据库
- **Maven**: 项目构建工具

### 前端
- **HTML5**: 页面结构
- **CSS3**: 样式设计
- **JavaScript (ES6+)**: 交互逻辑
- **Fetch API**: HTTP请求

## 功能特性

- ✅ 学生信息的增删改查（CRUD）
- ✅ 条件搜索（姓名模糊查询、年级精确查询、专业模糊查询）
- ✅ 批量删除
- ✅ 数据统计
- ✅ 响应式设计
- ✅ 统一异常处理
- ✅ 跨域配置

## 快速开始

### 1. 环境准备

确保已安装以下环境：
- JDK 1.8 或更高版本
- Maven 3.6+
- MySQL 8.0+

### 2. 数据库配置

1. 创建数据库并导入初始数据：
```sql
-- 执行 database.sql 文件
source database.sql;
```

2. 修改数据库连接配置（`src/main/resources/application.yml`）：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_management?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: root  # 修改为你的数据库用户名
    password: root  # 修改为你的数据库密码
```

### 3. 运行项目

#### 方式一：使用Maven命令
```bash
# 进入项目目录
cd springbootuser

# 编译项目
mvn clean compile

# 运行项目
mvn spring-boot:run
```

#### 方式二：使用IDE
1. 使用IDEA或Eclipse导入Maven项目
2. 运行 `StudentManagementApplication.java` 主类

### 4. 访问系统

项目启动成功后，在浏览器中访问：
```
http://localhost:8080
```

## API接口文档

### 基础路径
```
/api/student
```

### 接口列表

| 接口 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 查询所有学生 | GET | /api/student/list | 获取所有学生列表 |
| 根据ID查询 | GET | /api/student/{id} | 根据ID获取学生详情 |
| 条件查询 | GET | /api/student/search | 根据条件查询学生 |
| 新增学生 | POST | /api/student/add | 新增学生信息 |
| 更新学生 | PUT | /api/student/update | 更新学生信息 |
| 删除学生 | DELETE | /api/student/{id} | 根据ID删除学生 |
| 批量删除 | DELETE | /api/student/batch | 批量删除学生 |
| 统计总数 | GET | /api/student/count | 统计学生总数 |

### 接口示例

#### 1. 查询所有学生
```javascript
GET /api/student/list

响应：
{
  "code": 200,
  "message": "查询成功",
  "data": [
    {
      "id": 1,
      "name": "张三",
      "age": 20,
      "gender": "男",
      "grade": "大二",
      "major": "计算机科学与技术",
      "phone": "13800138001",
      "email": "zhangsan@example.com"
    }
  ]
}
```

#### 2. 新增学生
```javascript
POST /api/student/add
Content-Type: application/json

请求体：
{
  "name": "李四",
  "age": 21,
  "gender": "女",
  "grade": "大三",
  "major": "软件工程",
  "phone": "13800138002",
  "email": "lisi@example.com"
}

响应：
{
  "code": 200,
  "message": "新增成功",
  "data": null
}
```

## 学习要点

### 1. Spring Boot注解
- `@SpringBootApplication`: 主启动类注解
- `@RestController`: 控制器注解
- `@Service`: 服务层注解
- `@Autowired`: 依赖注入
- `@Transactional`: 事务管理

### 2. MyBatis使用
- Mapper接口定义
- XML映射文件配置
- 动态SQL（`<if>`, `<where>`, `<foreach>`等）
- 结果映射

### 3. RESTful API设计
- GET: 查询操作
- POST: 新增操作
- PUT: 更新操作
- DELETE: 删除操作

### 4. 前端技术
- Fetch API使用
- DOM操作
- 事件处理
- 模态框实现

## 常见问题

### 1. 数据库连接失败
- 检查MySQL服务是否启动
- 检查数据库用户名和密码是否正确
- 检查数据库是否存在

### 2. 跨域问题
项目已配置跨域，如仍有问题，请检查浏览器控制台错误信息。

### 3. 端口冲突
默认端口为8080，如被占用，可在`application.yml`中修改：
```yaml
server:
  port: 8081
```

## 扩展建议

1. 添加分页功能
2. 添加用户登录和权限管理
3. 使用Vue.js或React重构前端
4. 添加日志记录
5. 添加单元测试
6. 使用Redis缓存
7. 添加文件上传功能


