package com.example.studentmanagement.mapper;

import com.example.studentmanagement.entity.Student;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 学生Mapper接口
 *
 * 该接口定义了对学生表的数据库操作方法
 * MyBatis会自动为该接口创建实现类（通过动态代理）
 *
 * 注解说明：
 * - @Param: 用于给方法参数命名，在XML中可以通过命名引用参数
 */
@Mapper
public interface StudentMapper {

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
    Student findById(@Param("id") Long id);

    /**
     * 根据条件查询学生列表
     *
     * @param name 姓名（模糊查询，可选）
     * @param grade 年级（精确查询，可选）
     * @param major 专业（模糊查询，可选）
     * @return 符合条件的学生列表
     */
    List<Student> findByCondition(@Param("name") String name,
                                  @Param("grade") String grade,
                                  @Param("major") String major);

    /**
     * 新增学生
     *
     * @param student 学生对象
     * @return 影响的行数（1表示成功，0表示失败）
     */
    int insert(Student student);

    /**
     * 更新学生信息
     *
     * @param student 学生对象
     * @return 影响的行数（1表示成功，0表示失败）
     */
    int update(Student student);

    /**
     * 根据ID删除学生
     *
     * @param id 学生ID
     * @return 影响的行数（1表示成功，0表示失败）
     */
    int deleteById(@Param("id") Long id);

    /**
     * 批量删除学生
     *
     * @param ids 学生ID列表
     * @return 影响的行数
     */
    int deleteBatch(@Param("ids") List<Long> ids);

    /**
     * 统计学生总数
     *
     * @return 学生总数
     */
    int count();

    /**
     * 检查学生姓名是否存在
     *
     * @param name 学生姓名
     * @return 存在返回1，不存在返回0
     */
    int checkNameExists(@Param("name") String name);

    String getPasswordByStudentId(@Param("studentId") String studentId);
}
