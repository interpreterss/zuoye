package com.example.studentmanagement;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 学生管理系统主启动类
 * 
 * @SpringBootApplication: Spring Boot应用启动注解，包含以下三个注解：
 *   - @Configuration: 标识该类为配置类
 *   - @EnableAutoConfiguration: 启用Spring Boot自动配置
 *   - @ComponentScan: 启用组件扫描，自动发现并注册Spring组件
 * 
 * @MapperScan: MyBatis的Mapper接口扫描注解
 *   - 扫描指定包下的所有Mapper接口，并自动创建其实现类
 */
@SpringBootApplication
@MapperScan("com.example.studentmanagement.mapper")
public class StudentManagementApplication {

    /**
     * 主方法：Spring Boot应用的入口点
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // SpringApplication.run(): 启动Spring Boot应用
        // 参数1: 应用主类的Class对象
        // 参数2: 命令行参数
        SpringApplication.run(StudentManagementApplication.class, args);
        
        // 应用启动成功提示
        System.out.println("\n========================================");
        System.out.println("学生管理系统启动成功！");
        System.out.println("访问地址: http://localhost:8080");
        System.out.println("========================================\n");
    }
}
