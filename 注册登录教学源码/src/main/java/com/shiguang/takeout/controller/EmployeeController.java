package com.shiguang.takeout.controller;

import com.shiguang.takeout.common.Result;
import com.shiguang.takeout.entity.Employee;
import com.shiguang.takeout.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 管理端账号创建接口
 *
 * 这就是管理端的「注册」入口：由已登录的管理员在后台新增一个员工账号。
 * 和用户端的自助注册不同 —— 管理端不允许自己注册自己，
 * 只能由已有管理员开通，这是权限上的基本要求。
 *
 * 这个接口需要令牌（不在 excludePathPatterns 里），
 * 所以它也顺带演示了「带令牌才能调用受保护接口」。
 */
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * 新增员工账号
     *
     * 请求体示例：
     * {
     *   "username": "wangwu",
     *   "password": "123456",
     *   "name": "王五",
     *   "phone": "13800000002",
     *   "role": "EMPLOYEE"
     * }
     */
    @PostMapping("/employee")
    public Result<Void> save(@RequestBody Employee employee) {
        employeeService.save(employee);
        return Result.success("账号创建成功", null);
    }

    /**
     * 按编号查账号
     *
     * 请求地址：GET /admin/employee/3
     * 路径里的 3 通过 @PathVariable 绑定到方法参数 id。
     * 这个接口在 /admin/** 下，需要带管理端令牌，否则被拦截器挡下返回 code=401。
     *
     * 查不到时 Service 返回 null，Result.success(null) 会给出 code=200、data=null，
     * 不会抛异常，也就不会出现 500。
     */
    @GetMapping("/employee/{id}")
    public Result<Employee> getById(@PathVariable Long id) {
        return Result.success(employeeService.getById(id));
    }

    /**
     * 按条件查列表（TASK 03）
     *
     * 请求地址：GET /admin/employees?name=王&status=1
     *
     * 两个参数都加了 @RequestParam(required = false)：
     *   - 传了就按条件筛，不传就是 null（不会报错）；
     *   - 两个都不传 → 查全部。
     * 这就是「传了就筛，不传就全查」。
     */
    @GetMapping("/employees")
    public Result<List<Employee>> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status) {
        return Result.success(employeeService.list(name, status));
    }

    /**
     * 批量禁用（作业任务 3）
     *
     * 请求地址：PUT /admin/employees/disable
     * 请求体是 id 数组，例如：[3, 4]
     * 把这些账号的 status 改成 0（禁用）。
     */
    @PutMapping("/employees/disable")
    public Result<Void> disable(@RequestBody List<Long> ids) {
        employeeService.disable(ids);
        return Result.success("批量禁用成功", null);
    }
}
