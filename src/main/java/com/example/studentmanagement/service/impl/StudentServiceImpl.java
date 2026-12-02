package com.example.studentmanagement.service.impl;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.mapper.StudentMapper;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 学生Service实现类
 *
 * @Service: Spring的服务层组件注解
 *   - 标识该类为Service层组件
 *   - Spring会自动扫描并创建该类的实例（单例模式）
 *   - 可以在其他类中通过@Autowired注入使用
 *
 * @Transactional: 事务管理注解
 *   - 保证方法执行的原子性（要么全部成功，要么全部失败）
 *   - 常用于涉及多个数据库操作的方法
 */
@Service
// 在类上添加@Transactional，表示该类所有public方法都启用事务管理
@Transactional(readOnly = true)
public class StudentServiceImpl implements StudentService {

    /**
     * 注入StudentMapper
     *
     * @Autowired: Spring的依赖注入注解
     *   - 自动装配（注入）依赖的对象
     *   - Spring容器会自动查找并注入匹配的Bean
     *   - 这里注入的是StudentMapper的代理实现类
     */
    @Autowired
    private StudentMapper studentMapper;

    /**
     * 查询所有学生
     *
     * @return 学生列表
     */
    @Override
    public List<Student> findAll() {
        // 直接调用Mapper的查询方法
        return studentMapper.findAll();
    }

    /**
     * 根据ID查询学生
     *
     * @param id 学生ID
     * @return 学生对象
     */
    @Override
    public Student findById(Long id) {
        // 参数校验
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("学生ID不能为空或小于等于0");
        }
        return studentMapper.findById(id);
    }

    /**
     * 根据条件查询学生列表
     *
     * @param name 姓名（模糊查询，可选）
     * @param grade 年级（精确查询，可选）
     * @param major 专业（模糊查询，可选）
     * @return 符合条件的学生列表
     */
    @Override
    public List<Student> findByCondition(String name, String grade, String major) {
        // 调用Mapper的条件查询方法
        // Mapper的XML中已经处理了空值情况，这里直接传递即可
        return studentMapper.findByCondition(name, grade, major);
    }

    /**
     * 新增学生
     *
     * 涉及数据修改，需要开启事务
     *
     * @param student 学生对象
     * @return 是否成功
     */
    @Override
    // 覆盖类上的readOnly配置，开启写事务
    @Transactional(readOnly = false)
    public boolean addStudent(Student student) {
        // 参数校验
        if (student == null) {
            throw new IllegalArgumentException("学生信息不能为空");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("学生姓名不能为空");
        }
        if (student.getAge() == null || student.getAge() <= 0) {
            throw new IllegalArgumentException("学生年龄不合法");
        }

        // 检查姓名是否已存在（可选的业务校验）
        // int count = studentMapper.checkNameExists(student.getName());
        // if (count > 0) {
        //     throw new IllegalArgumentException("学生姓名已存在");
        // }

        // 调用Mapper的插入方法
        int rows = studentMapper.insert(student);

        // 返回是否成功（影响行数 > 0 表示成功）
        return rows > 0;
    }

    /**
     * 更新学生信息
     *
     * @param student 学生对象
     * @return 是否成功
     */
    @Override
    @Transactional(readOnly = false)
    public boolean updateStudent(Student student) {
        // 参数校验
        if (student == null || student.getId() == null) {
            throw new IllegalArgumentException("学生信息或ID不能为空");
        }

        // 检查学生是否存在
        Student existStudent = studentMapper.findById(student.getId());
        if (existStudent == null) {
            throw new IllegalArgumentException("学生不存在");
        }

        // 调用Mapper的更新方法
        int rows = studentMapper.update(student);
        return rows > 0;
    }

    /**
     * 根据ID删除学生
     *
     * @param id 学生ID
     * @return 是否成功
     */
    @Override
    @Transactional(readOnly = false)
    public boolean deleteStudent(Long id) {
        // 参数校验
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("学生ID不合法");
        }

        // 检查学生是否存在
        Student student = studentMapper.findById(id);
        if (student == null) {
            throw new IllegalArgumentException("学生不存在");
        }

        // 调用Mapper的删除方法
        int rows = studentMapper.deleteById(id);
        return rows > 0;
    }

    /**
     * 批量删除学生
     *
     * @param ids 学生ID列表
     * @return 是否成功
     */
    @Override
    @Transactional(readOnly = false)
    public boolean deleteBatch(List<Long> ids) {
        // 参数校验
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("学生ID列表不能为空");
        }

        // 调用Mapper的批量删除方法
        int rows = studentMapper.deleteBatch(ids);

        // 返回是否全部删除成功
        return rows == ids.size();
    }

    /**
     * 统计学生总数
     *
     * @return 学生总数
     */
    @Override
    public int count() {
        return studentMapper.count();
    }

    @Override
    public String getPasswordByStudentId(String studentId) {
        return studentMapper.getPasswordByStudentId(studentId);
    }
}
