package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Result;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学生Controller控制器
 * 
 * Controller层（控制层）：
 * - 负责接收前端HTTP请求
 * - 调用Service层处理业务逻辑
 * - 返回响应结果给前端
 * 
 * @RestController: Spring的控制器注解
 *   - 是@Controller和@ResponseBody的组合注解
 *   - 表示该类是控制器，且所有方法返回值都会自动转为JSON格式
 * 
 * @RequestMapping: 请求映射注解
 *   - 定义控制器的基础URL路径
 *   - 所有方法的URL都会加上这个前缀
 */
@RestController
@RequestMapping("/api/student")
public class StudentController {

    /**
     * 注入StudentService
     */
    @Autowired
    private StudentService studentService;

    /**
     * 查询所有学生
     * 
     * @GetMapping: 处理GET请求的注解
     *   - 等价于@RequestMapping(method = RequestMethod.GET)
     *   - 用于查询操作
     * 
     * 访问地址: GET http://localhost:8080/api/student/list
     */
    @GetMapping("/list")
    public Result<List<Student>> list() {
        try {
            // 调用Service查询所有学生
            List<Student> students = studentService.findAll();
            // 返回成功结果
            return Result.success("查询成功", students);
        } catch (Exception e) {
            // 返回失败结果
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID查询学生
     * 
     * @PathVariable: 路径变量注解
     *   - 从URL路径中获取参数值
     *   - 例如: /api/student/1 中的 1 会被赋值给id参数
     * 
     * 访问地址: GET http://localhost:8080/api/student/1
     */
    @GetMapping("/{id}")
    public Result<Student> getById(@PathVariable Long id) {
        try {
            // 调用Service根据ID查询学生
            Student student = studentService.findById(id);
            if (student == null) {
                return Result.error("学生不存在");
            }
            return Result.success("查询成功", student);
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据条件查询学生
     * 
     * @RequestParam: 请求参数注解
     *   - 从URL查询参数中获取值
     *   - required = false 表示参数可选
     *   - 例如: /api/student/search?name=张三&grade=大二
     * 
     * 访问地址: GET http://localhost:8080/api/student/search
     */
    @GetMapping("/search")
    public Result<List<Student>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String grade,
            @RequestParam(required = false) String major) {
        try {
            // 调用Service根据条件查询
            List<Student> students = studentService.findByCondition(name, grade, major);
            return Result.success("查询成功", students);
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 新增学生
     * 
     * @PostMapping: 处理POST请求的注解
     *   - 用于新增操作
     * 
     * @RequestBody: 请求体注解
     *   - 将请求体中的JSON数据自动转换为Java对象
     *   - 前端需要发送JSON格式的数据
     * 
     * 访问地址: POST http://localhost:8080/api/student/add
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Student student) {
        try {
            // 调用Service新增学生
            boolean success = studentService.addStudent(student);
            if (success) {
                return Result.success("新增成功");
            } else {
                return Result.error("新增失败");
            }
        } catch (Exception e) {
            return Result.error("新增失败：" + e.getMessage());
        }
    }

    /**
     * 更新学生信息
     * 
     * @PutMapping: 处理PUT请求的注解
     *   - 用于更新操作
     * 
     * 访问地址: PUT http://localhost:8080/api/student/update
     */
    @PutMapping("/update")
    public Result<String> update(@RequestBody Student student) {
        try {
            // 调用Service更新学生
            boolean success = studentService.updateStudent(student);
            if (success) {
                return Result.success("更新成功");
            } else {
                return Result.error("更新失败");
            }
        } catch (Exception e) {
            return Result.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除学生
     * 
     * @DeleteMapping: 处理DELETE请求的注解
     *   - 用于删除操作
     * 
     * 访问地址: DELETE http://localhost:8080/api/student/1
     */
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        try {
            // 调用Service删除学生
            boolean success = studentService.deleteStudent(id);
            if (success) {
                return Result.success("删除成功");
            } else {
                return Result.error("删除失败");
            }
        } catch (Exception e) {
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    /**
     * 批量删除学生
     * 
     * 访问地址: DELETE http://localhost:8080/api/student/batch
     */
    @DeleteMapping("/batch")
    public Result<String> deleteBatch(@RequestBody List<Long> ids) {
        try {
            // 调用Service批量删除学生
            boolean success = studentService.deleteBatch(ids);
            if (success) {
                return Result.success("批量删除成功");
            } else {
                return Result.error("批量删除失败");
            }
        } catch (Exception e) {
            return Result.error("批量删除失败：" + e.getMessage());
        }
    }

    /**
     * 统计学生总数
     * 
     * 访问地址: GET http://localhost:8080/api/student/count
     */
    @GetMapping("/count")
    public Result<Integer> count() {
        try {
            // 调用Service统计学生总数
            int count = studentService.count();
            return Result.success("查询成功", count);
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }
}
