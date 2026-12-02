package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Result;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
public class LoginController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/login")
    public Result<String> login(@RequestParam String studentId,
                                @RequestParam String password,
                                HttpSession session) {
        String dbPwd = studentService.getPasswordByStudentId(studentId);
        if (dbPwd == null) {
            return Result.error("学号不存在");
        }
        if (!dbPwd.equals(password)) {
            return Result.error("密码错误");
        }
        session.setAttribute("loginUser", studentId);
        return Result.success("登录成功", null);
    }
}
