package com.example.studentmanagement.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * 学生实体类
 * 
 * 该类对应数据库中的student表
 * 实现Serializable接口以支持序列化（如缓存、网络传输等）
 * 
 * 注：本项目未使用Lombok，手动编写getter/setter方法以便学习理解
 */
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 学生ID（主键，自增）
     */
    private Long id;

    /**
     * 学生姓名
     */
    private String name;

    /**
     * 学生年龄
     */
    private Integer age;

    /**
     * 学生性别
     */
    private String gender;

    /**
     * 学生年级
     */
    private String grade;

    /**
     * 学生专业
     */
    private String major;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 电子邮箱
     */
    private String email;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    // ==================== 构造方法 ====================

    /**
     * 无参构造方法
     * MyBatis在映射结果集时需要无参构造方法
     */
    public Student() {
    }

    /**
     * 全参构造方法（不包含id和时间字段）
     * 用于创建新学生时使用
     */
    public Student(String name, Integer age, String gender, String grade, 
                   String major, String phone, String email) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.grade = grade;
        this.major = major;
        this.phone = phone;
        this.email = email;
    }

    // ==================== Getter和Setter方法 ====================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    // ==================== toString方法 ====================

    /**
     * 重写toString方法，方便调试和日志输出
     */
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", grade='" + grade + '\'' +
                ", major='" + major + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}
