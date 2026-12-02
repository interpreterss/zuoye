package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;

import java.util.List;

/**
 * 学生Service接口
 *
 * Service层（业务逻辑层）：
 * - 负责处理业务逻辑
 * - 调用Mapper层进行数据操作
 * - 对外提供业务方法
 *
 * 采用接口+实现类的方式，便于扩展和测试
 */
public interface StudentService {

    /**
     * 查询所有学生
     *
     * @return 学生列表
     */
    List<Student> findAll();

    /**
     * 根据ID查询学生
     *
     * @param id 学生ID
     * @return 学生对象
     */
    Student findById(Long id);

    /**
     * 根据条件查询学生列表
     *
     * @param name 姓名（模糊查询，可选）
     * @param grade 年级（精确查询，可选）
     * @param major 专业（模糊查询，可选）
     * @return 符合条件的学生列表
     */
    List<Student> findByCondition(String name, String grade, String major);

    /**
     * 新增学生
     *
     * @param student 学生对象
     * @return 是否成功
     */
    boolean addStudent(Student student);

    /**
     * 更新学生信息
     *
     * @param student 学生对象
     * @return 是否成功
     */
    boolean updateStudent(Student student);

    /**
     * 根据ID删除学生
     *
     * @param id 学生ID
     * @return 是否成功
     */
    boolean deleteStudent(Long id);

    /**
     * 批量删除学生
     *
     * @param ids 学生ID列表
     * @return 是否成功
     */
    boolean deleteBatch(List<Long> ids);

    /**
     * 统计学生总数
     *
     * @return 学生总数
     */
    int count();

    String getPasswordByStudentId(String studentId);
}
