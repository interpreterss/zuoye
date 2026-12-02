# 学生信息管理系统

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
    │   │   ├── StudentManagementApplication.java    # SpringBoot启动主类
    │   │   ├── config/                              # 配置类目录
    │   │   │   ├── CorsConfig.java                  # 跨域访问配置
    │   │   │   ├── GlobalExceptionHandler.java      # 全局异常捕获处理器
    │   │   │   ├── LoginInterceptor.java            # 登录拦截器
    │   │   │   └── WebConfig.java                   # Web相关配置
    │   │   ├── controller/                          # 控制器层目录
    │   │   │   ├── CaptchaController.java            # 验证码接口控制器
    │   │   │   ├── LoginController.java             # 登录功能控制器
    │   │   │   └── StudentController.java           # 学生信息控制器
    │   │   ├── entity/                              # 实体类目录
    │   │   │   ├── Result.java                      # 统一返回结果实体
    │   │   │   ├── Student.java                     # 学生实体类
    │   │   │   └── User.java                        # 用户账号实体类
    │   │   ├── mapper/                              # Mapper接口目录
    │   │   │   ├── StudentMapper.java               # 学生数据操作接口
    │   │   │   └── UserMapper.java                  # 用户账号数据操作接口
    │   │   └── service/                             # 业务服务层目录
    │   │       ├── StudentService.java              # 学生业务接口
    │   │       └── impl/
    │   │           └── StudentServiceImpl.java      # 学生业务实现类
    │   └── resources/
    │       ├── application.yml                      # SpringBoot配置文件
    │       ├── mapper/
    │       │   ├── StudentMapper.xml                # 学生MyBatis映射文件
    │       │   └── UserMapper.xml                   # 用户MyBatis映射文件
    │       └── static/                              # 静态资源目录
    │           ├── index.html                       # 系统主页
    │           ├── login.html                       # 登录页面
    │           ├── css/
    │           │   └── style.css                    # 页面样式文件
    │           └── js/
    │               ├── api.js                       # 请求接口封装脚本
    │               └── main.js                      # 页面主逻辑脚本
    └── test/
        └── java/                                    # 单元测试代码目录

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

- ✅ 管理员对所有学生信息的增删改查
- ✅ 学生登录仅可改动自己的信息
- ✅ 验证码登录
- ✅ 条件搜索（姓名模糊查询、年级精确查询、专业模糊查询）
- ✅ 批量删除
- ✅ 数据统计
- ✅ 响应式设计
- ✅ 统一异常处理
- ✅ 跨域配置

### 接口列表

| 接口 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 查询所有学生 | GET | /api/student/list | 获取学生列表，管理员查看全部，普通学生仅查看自己 |
| 根据ID查询学生 | GET | /api/student/{id} | 根据ID获取学生详情，学生只能查看自身信息 |
| 条件查询学生 | GET | /api/student/search | 根据姓名、年级、专业条件查询学生 |
| 新增学生 | POST | /api/student/add | 管理员新增学生信息 |
| 更新学生 | PUT | /api/student/update | 管理员可修改全部，普通学生仅修改自己信息 |
| 删除学生 | DELETE | /api/student/{id} | 管理员根据ID删除单条学生记录 |
| 批量删除学生 | DELETE | /api/student/batch | 管理员批量删除多条学生记录 |
| 统计学生数量 | GET | /api/student/count | 管理员返回总人数，学生固定返回1 |
| 用户登录 | POST | /api/user/login | 用户账号密码登录，写入session |
| 验证码获取 | GET | /api/captcha | 获取图片验证码 |
| 退出登录 | GET | /api/user/logout | 清除session，退出登录 |

