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


